package com.ktdsuniversity.edu.domain.survey.answer.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ktdsuniversity.edu.domain.survey.answer.dao.SurveyAnswerDao;
import com.ktdsuniversity.edu.domain.survey.answer.vo.SurveyAnswerVO;
import com.ktdsuniversity.edu.domain.survey.answer.vo.request.SurveyAnswerItemVO;
import com.ktdsuniversity.edu.domain.survey.answer.vo.request.SurveyAnswerSubmitVO;
import com.ktdsuniversity.edu.domain.survey.answerOption.vo.SurveyAnswerOptionVO;
import com.ktdsuniversity.edu.domain.survey.submit.vo.SurveySubmitVO;
import com.ktdsuniversity.edu.domain.survey.target.dao.TargetDao;
import com.ktdsuniversity.edu.domain.survey.target.vo.TargetVO;

@Service
public class SurveyAnswerServiceImpl implements SurveyAnswerService{

	@Autowired
	private SurveyAnswerDao surveyAnswerDao;
	@Autowired
	private TargetDao targetDao;
	
	@Override
	public boolean createSurveyAnswer(SurveyAnswerSubmitVO surveyAnswerSubmitVO) {

		String svId = surveyAnswerSubmitVO.getSvId();
        String usrId = surveyAnswerSubmitVO.getUsrId();
        List<SurveyAnswerItemVO> answers = surveyAnswerSubmitVO.getAnswers();

        if (svId == null || svId.isBlank()) {
            throw new RuntimeException("설문 ID가 없습니다.");
        }

        if (usrId == null || usrId.isBlank()) {
            throw new RuntimeException("사용자 ID가 없습니다.");
        }

        if (answers == null || answers.isEmpty()) {
            throw new RuntimeException("제출할 답변이 없습니다.");
        }

        // 1. 설문 대상자 조회(url 방어 코드)
        TargetVO targetVO = new TargetVO();
        targetVO.setSvId(svId);
        targetVO.setUsrId(usrId);

        TargetVO targetSearchVO = targetDao.selectSurveyTarget(targetVO);

        if (targetSearchVO == null) {
            throw new RuntimeException("설문 대상자가 아닙니다.");
        }

        if (targetSearchVO.getTrgtYn().equals("Y")) {
            throw new RuntimeException("이미 제출 완료된 설문입니다.");
        }

        if (targetSearchVO.getTrgtYn().equals("C")) {
            throw new RuntimeException("응답 취소된 설문은 제출할 수 없습니다.");
        }

        // 2. 설문 제출자 테이블 저장
        SurveySubmitVO surveySubmitVO = new SurveySubmitVO();
        surveySubmitVO.setSvId(svId);
        surveySubmitVO.setTrgtId(targetSearchVO.getTrgtId());

        surveyAnswerDao.insertSurveySubmit(surveySubmitVO);

        String sbmtId = surveySubmitVO.getSbmtId();

        if (sbmtId == null || sbmtId.isBlank()) {
            throw new RuntimeException("제출 ID 생성에 실패했습니다.");
        }

        // 3. 질문별 답변 저장
        for (SurveyAnswerItemVO item : answers) {
            SurveyAnswerVO surveyAnswerVO = new SurveyAnswerVO();
            surveyAnswerVO.setSbmtId(sbmtId);
            surveyAnswerVO.setQstId(item.getQuestionId());

            // 입력형: ANS_TEXT 저장
            if (item.getEnvId().equals("050200")) {
                surveyAnswerVO.setAnswText(item.getAnswerText());
            }

            surveyAnswerDao.insertSurveyAnswer(surveyAnswerVO);
            String answId = surveyAnswerVO.getAnswId();
            if (answId == null || answId.isBlank()) {
                throw new RuntimeException("답변 ID 생성에 실패했습니다.");
            }
            // 척도형 / 선택형: 선택 옵션 저장
            if (item.getEnvId().equals("050100") || item.getEnvId().equals("050300")) {

                List<String> selectedOptions = item.getSelectedOptions();
                if (selectedOptions == null || selectedOptions.isEmpty()) {
                    continue;
                }
                for (String optId : selectedOptions) {

                    if (optId == null || optId.isBlank()) {
                        throw new RuntimeException("선택지 ID가 없습니다.");
                    }

                    SurveyAnswerOptionVO surveyAnswerOptionVO = new SurveyAnswerOptionVO();
                    surveyAnswerOptionVO.setAnswId(answId);
                    surveyAnswerOptionVO.setOptId(optId);

                    surveyAnswerDao.insertSurveyAnswerOption(surveyAnswerOptionVO);
                }
            }
        }

        // 4. 대상자 상태 응답 완료로 변경
        TargetVO updateTargetVO = new TargetVO();
        updateTargetVO.setSvId(svId);
        updateTargetVO.setUsrId(usrId);
        updateTargetVO.setTrgtYn("Y");

        int result = targetDao.updateTargetYn(updateTargetVO);

        return result == 1;
	}

}
