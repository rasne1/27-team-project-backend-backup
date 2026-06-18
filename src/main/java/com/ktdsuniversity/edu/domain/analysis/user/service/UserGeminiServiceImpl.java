package com.ktdsuniversity.edu.domain.analysis.user.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ktdsuniversity.edu.domain.analysis.user.vo.response.UserAnalysisReportDTO;
import com.ktdsuniversity.edu.domain.course.dao.CourseDao;
import com.ktdsuniversity.edu.domain.course.vo.response.CourseResponseDTO;
import com.ktdsuniversity.edu.domain.user.dao.UserSkillDao;
import com.ktdsuniversity.edu.domain.user.vo.response.UserSkillResponseDTO;
import com.ktdsuniversity.edu.exception.ApiException;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserGeminiServiceImpl implements UserGeminiService {
    private static final String REPORT_DIR =
            System.getProperty("user.home") + File.separator + "project"
                    + File.separator + "analysis" + File.separator;

    @Autowired
    private ChatClient chatClient;

    @Autowired
    private UserSkillDao userSkillDao;

    @Autowired
    private CourseDao courseDao;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void generateAndSave(String usrPkId) {

        String today = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String filePath = REPORT_DIR + "user_" + usrPkId + "_" + today + "_report.json";

        File existingFile = new File(filePath);
        if (existingFile.exists()) {
            throw new ApiException(HttpStatus.BAD_REQUEST.value(), "오늘은 이미 분석을 완료했습니다.");
        }

        List<UserSkillResponseDTO> mySkills = this.userSkillDao.selectMySkillByUsrId(usrPkId);

        List<CourseResponseDTO> courseList = this.courseDao.selectAllCourseForAi();

        String skillSummary = mySkills.stream()
                .map(s -> String.format("- %s | 숙련도: %s | 사용연차: %d년",
                        s.getSkillName(), s.getEnvSkillLevel(), s.getUserSkillUseYear()))
                .collect(Collectors.joining("\n"));

        String courseSummary = courseList.stream()
                .map(c -> {
                    String skills = c.getSkillList() == null ? "" :
                            c.getSkillList().stream()
                            .map(sk -> sk.getSkillName())
                            .collect(Collectors.joining(", "));
                    return String.format("- [%s] %s | 난이도: %s | 관련스킬: %s | 설명: %s",
                            c.getCourseId(),
                            c.getCourseTitle(),
                            c.getEnvCourseLevel() != null ? c.getEnvCourseLevel().getEnvName() : "-",
                            skills,
                            c.getCourseDescription() != null ? c.getCourseDescription().substring(0,
                                    Math.min(50, c.getCourseDescription().length())) : "-");
                })
                .collect(Collectors.joining("\n"));

        String prompt = """
            IT 교육 플랫폼 사용자의 스킬 현황과 개설된 강의 목록이다.

            [나의 스킬]
            %s

            [개설된 강의]
            %s

            아래 JSON 형식으로만 응답해라. 다른 텍스트 절대 포함 금지.

            {
              "skillAnalysis": ["현재 스킬 분석 및 앞으로 배워야 할 항목 2~3문항을 개조식으로 ""(쌍따옴표)와,(콤마)로 구분하여 배열로 작성. 문항 별 20자 내외로 작성. 존댓말 금지. "],
              "courseRecommendList": [
                { "courseId": "강의ID", "courseTitle": "강의명", "reason": "20자 이내. 구체적 작성. 존댓말 금지." },
                { "courseId": "강의ID", "courseTitle": "강의명", "reason": "20자 이내. 구체적 작성. 존댓말 금지." },
                { "courseId": "강의ID", "courseTitle": "강의명", "reason": "20자 이내. 구체적 작성. 존댓말 금지." }
              ],
              "trendList": [
                { "techName": "기술명", "reason": "10자 이내. 존댓말 금지." },
                { "techName": "기술명", "reason": "10자 이내. 존댓말 금지." },
                { "techName": "기술명", "reason": "10자 이내. 존댓말 금지." }
              ]
            }
            """.formatted(skillSummary, courseSummary);

        String geminiResponse = this.chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        String cleanJson = geminiResponse
                .replaceAll("(?s)```json\\s*", "")
                .replaceAll("```", "")
                .trim();

        UserAnalysisReportDTO dto;
        try {
            dto = this.objectMapper.readValue(cleanJson, UserAnalysisReportDTO.class);
        } catch (Exception e) {
            dto = new UserAnalysisReportDTO();
            dto.setSkillAnalysis(List.of("분석 실패"));
        }
        dto.setGeneratedAt(
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
        );

        this.deleteOldReports(usrPkId);
        this.writeFile(filePath, dto);
    }

    @Override
    public UserAnalysisReportDTO getReport(String usrPkId) {
        String today = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String filePath = REPORT_DIR + "user_" + usrPkId + "_" + today + "_report.json";
        return this.readFile(
                filePath,
                UserAnalysisReportDTO.class,
                () -> {
                    UserAnalysisReportDTO empty = new UserAnalysisReportDTO();
                    empty.setSkillAnalysis(List.of("분석 결과가 없습니다."));
                    return empty;
                }
        );
    }

    private void deleteOldReports(String usrPkId) {
        File dir = new File(REPORT_DIR);
        if (!dir.exists()) return;
        File[] oldFiles = dir.listFiles((d, name) ->
                name.startsWith("user_" + usrPkId + "_") && name.endsWith("_report.json")
        );
        if (oldFiles == null) return;
        for (File f : oldFiles) {
            f.delete();
        }
    }

    private void writeFile(String path, Object data) {
        try {
            File file = new File(path);
            file.getParentFile().mkdirs();
            this.objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, data);
        } catch (Exception e) {
            throw new RuntimeException("파일 저장 실패: " + path, e);
        }
    }

    private <T> T readFile(String path, Class<T> type, java.util.function.Supplier<T> fallback) {
        try {
            File file = new File(path);
            if (!file.exists()) return fallback.get();
            return this.objectMapper.readValue(file, type);
        } catch (Exception e) {
            return fallback.get();
        }
    }
}
