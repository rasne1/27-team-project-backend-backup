package com.ktdsuniversity.edu.domain.survey.form.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ktdsuniversity.edu.domain.survey.form.dao.SurveyFormDao;
import com.ktdsuniversity.edu.domain.survey.form.vo.SurveyFormVO;
import com.ktdsuniversity.edu.domain.survey.form.vo.response.SurveyFormOptionVO;
import com.ktdsuniversity.edu.domain.survey.form.vo.response.SurveyFormPartVO;
import com.ktdsuniversity.edu.domain.survey.form.vo.response.SurveyFormQuestionVO;
import com.ktdsuniversity.edu.domain.survey.target.dao.TargetDao;
import com.ktdsuniversity.edu.domain.survey.target.vo.TargetVO;

@Service
public class SurveyFormServiceImpl implements SurveyFormService{

	@Autowired
	private SurveyFormDao surveyFormDao;
	@Autowired
	private TargetDao targetDao;
	
	@Transactional
	@Override
	public SurveyFormVO findSurveyForm(String svId, String usrId) {

		 // 1. 현재 로그인 사용자가 이 설문의 대상자인지 확인
		TargetVO targetVO = new TargetVO();
		targetVO.setSvId(svId);
		targetVO.setUsrId(usrId);

		int targetCount = targetDao.countSurveyTarget(targetVO);
		
        if (targetCount == 0) {
            throw new RuntimeException("설문 응답 대상자가 아닙니다.");
        }

        // 2. 설문 기본정보 조회
        SurveyFormVO surveyForm = surveyFormDao.selectSurveyInfo(svId);

        if (surveyForm == null) {
            throw new RuntimeException("존재하지 않는 설문입니다.");
        }

        // 3. 분야 목록 조회
        List<SurveyFormPartVO> parts = surveyFormDao.selectSurveyParts(svId);

        // 4. 분야별 질문 + 질문별 선택지 조회
        for (SurveyFormPartVO part : parts) {
            List<SurveyFormQuestionVO> questions =
                    surveyFormDao.selectQuestionsByPartId(part.getSectionId());

            for (SurveyFormQuestionVO question : questions) {
                List<SurveyFormOptionVO> options =
                        surveyFormDao.selectOptionsByQuestionId(question.getQuestionId());

                question.setOptions(options);
            }

            part.setQuestions(questions);
        }

        surveyForm.setSections(parts);

        return surveyForm;
	}

}
