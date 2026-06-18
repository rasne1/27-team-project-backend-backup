package com.ktdsuniversity.edu.domain.analysis.admin.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ktdsuniversity.edu.domain.analysis.admin.vo.SkillStatsVO;
import com.ktdsuniversity.edu.domain.analysis.admin.vo.response.AdminAnalysisReportDTO;
import com.ktdsuniversity.edu.domain.analysis.admin.vo.response.AdminSkillTrendDTO;
import com.ktdsuniversity.edu.domain.analysis.admin.vo.response.AdminSkillTrendDTO.TrendItem;
import com.ktdsuniversity.edu.domain.user.dao.UserSkillDao;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminGeminiServiceImpl implements AdminGeminiService {

    private static final String REPORT_FILE_PATH =
            System.getProperty("user.home") + File.separator + "project"
                    + File.separator + "analysis" + File.separator + "admin_analysis_report.json";

    private static final String TREND_FILE_PATH =
            System.getProperty("user.home") + File.separator + "project"
                    + File.separator + "analysis" + File.separator + "admin_skill_trend.json";

    @Autowired
    private ChatClient chatClient;

    @Autowired
    private UserSkillDao userSkillDao;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void generateAndSave() {

        List<SkillStatsVO> skillStats = this.userSkillDao.selectSkillStatsForAi();

        this.saveTrendData(skillStats);

        String skillSummary = skillStats.stream()
                .map(s -> String.format("- %s | 보유자: %d명 | 평균연차: %.1f년 | 숙련도: %s",
                        s.getSkillName(), s.getUserCount(), s.getAvgUseYear(), s.getAvgSkillLevel()))
                .collect(Collectors.joining("\n"));

        String prompt = """
                IT 교육 플랫폼 사용자 스킬 현황이다.

                [스킬 현황]
                %s

                아래 JSON 형식으로만 응답해라. 다른 텍스트 절대 포함 금지.

                {
                  "weaknessComment": ["공통 약점 분석 항목 2~3문힝을 개조식으로 ""(쌍따옴표)와,(콤마)로 구분하여 배열로 작성. 존댓말 금지. "],
                  "packageList": [
                    { "packageName": "패키지명", "reason": "10자 이내 핵심만. 존댓말 금지." },
                    { "packageName": "패키지명", "reason": "10자 이내 핵심만. 존댓말 금지." },
                    { "packageName": "패키지명", "reason": "10자 이내 핵심만. 존댓말 금지." }
                  ]
                }
                """.formatted(skillSummary);

        String geminiResponse = this.chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        String cleanJson = geminiResponse
                .replaceAll("(?s)```json\\s*", "")
                .replaceAll("```", "")
                .trim();

        AdminAnalysisReportDTO dto;
        try {
            dto = this.objectMapper.readValue(cleanJson, AdminAnalysisReportDTO.class);
        } catch (Exception e) {
            dto = new AdminAnalysisReportDTO();
            dto.setWeaknessComment(List.of("분석 파싱 실패: "));
        }
        dto.setGeneratedAt(
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
        );

        this.writeFile(REPORT_FILE_PATH, dto);
    }

    @Override
    public AdminAnalysisReportDTO getReport() {
        return this.readFile(REPORT_FILE_PATH, AdminAnalysisReportDTO.class,
                () -> {
                    AdminAnalysisReportDTO empty = new AdminAnalysisReportDTO();
                    empty.setWeaknessComment(List.of("아직 분석 결과가 없습니다. 분석 실행 버튼을 눌러주세요."));
                    return empty;
                });
    }

    @Override
    public AdminSkillTrendDTO getTrend() {
        return this.readFile(TREND_FILE_PATH, AdminSkillTrendDTO.class,
                () -> {
                    AdminSkillTrendDTO empty = new AdminSkillTrendDTO();
                    empty.setTrendList(List.of());
                    return empty;
                });
    }

    private void saveTrendData(List<SkillStatsVO> skillStats) {
        AdminSkillTrendDTO trendDTO = new AdminSkillTrendDTO();
        List<TrendItem> trendList = skillStats.stream().map(s -> {
            TrendItem item = new TrendItem();
            item.setSkillName(s.getSkillName());
            item.setUserCount(s.getUserCount());
            item.setAvgUseYear(s.getAvgUseYear());
            item.setAvgSkillLevel(s.getAvgSkillLevel());
            return item;
        }).collect(Collectors.toList());
        trendDTO.setTrendList(trendList);
        trendDTO.setGeneratedAt(
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
        );
        this.writeFile(TREND_FILE_PATH, trendDTO);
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