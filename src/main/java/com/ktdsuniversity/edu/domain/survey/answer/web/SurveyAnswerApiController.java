package com.ktdsuniversity.edu.domain.survey.answer.web;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ktdsuniversity.edu.domain.survey.answer.service.SurveyAnswerService;
import com.ktdsuniversity.edu.domain.survey.answer.vo.request.SurveyAnswerSubmitVO;
import com.ktdsuniversity.edu.domain.user.vo.UserVO;
import com.ktdsuniversity.edu.security.authenticate.user.SecurityUser;

@Controller
public class SurveyAnswerApiController {
	
	@Autowired
	private SurveyAnswerService surveyAnswerService;

	@ResponseBody
	@PostMapping("/api/surveys/answers/submit")
	public Map<String, Boolean> submitSurveyAnswer(@RequestBody SurveyAnswerSubmitVO surveyAnswerSubmitVO, Authentication authentication) {
	    
	    SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
	    UserVO user = securityUser.getUserVO();
	    
	    String svId = surveyAnswerSubmitVO.getSvId();
	    String usrId = user.getUsrId();
	    surveyAnswerSubmitVO.setSvId(svId);
	    surveyAnswerSubmitVO.setUsrId(usrId);

	    boolean result = surveyAnswerService.createSurveyAnswer(surveyAnswerSubmitVO);
	    
	    return Map.of("result", result);
	}
}
