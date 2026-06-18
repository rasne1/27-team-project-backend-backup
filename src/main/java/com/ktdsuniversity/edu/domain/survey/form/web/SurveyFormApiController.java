package com.ktdsuniversity.edu.domain.survey.form.web;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.survey.form.service.SurveyFormService;
import com.ktdsuniversity.edu.domain.survey.form.vo.SurveyFormVO;
import com.ktdsuniversity.edu.domain.user.vo.UserVO;
import com.ktdsuniversity.edu.security.authenticate.user.SecurityUser;

@Controller
public class SurveyFormApiController {

	@Autowired
	private SurveyFormService surveyFormService;
	
	// 사용자 설문조사 리스트 보여주기
	@GetMapping("/api/surveys/{svId}/form")
	@ResponseBody
	public ResponseEntity<ResponseDTO> viewUserSurveyForm(
	        @PathVariable String svId,
	        Authentication authentication) {

	    SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
	    UserVO user = securityUser.getUserVO();

	    String usrId = user.getUsrId();

	    SurveyFormVO surveyForm = surveyFormService.findSurveyForm(svId, usrId);

	    return ResponseEntity.ok(
	    	    new ResponseDTO(HttpStatus.OK.value(), surveyForm)
	    	);
	}
}
