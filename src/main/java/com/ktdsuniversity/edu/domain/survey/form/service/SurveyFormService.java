package com.ktdsuniversity.edu.domain.survey.form.service;

import com.ktdsuniversity.edu.domain.survey.form.vo.SurveyFormVO;

public interface SurveyFormService {

	SurveyFormVO findSurveyForm(String svId, String usrId);

}
