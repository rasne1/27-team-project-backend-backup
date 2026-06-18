package com.ktdsuniversity.edu.domain.survey.result.web;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.survey.result.service.SurveyResultService;
import com.ktdsuniversity.edu.domain.survey.result.vo.SurveyStatVO;
import com.ktdsuniversity.edu.domain.survey.result.vo.SurveyTextAnswerVO;

@Controller
public class SurveyResultApiController {
	
	@Autowired
	private SurveyResultService surveyResultService;
	
	@PreAuthorize("hasAnyRole('020100', '020200')")
	@GetMapping("/api/surveys/{svId}/stat")
	@ResponseBody
	public ResponseEntity<ResponseDTO> viewSurveyStat(@PathVariable String svId){
		List<SurveyStatVO> stat = this.surveyResultService.findSurveyStat(svId);
		Map<String, Object> jsonResult = new HashMap<>();
		jsonResult.put("result", stat);
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), jsonResult));
	}
	
	@PreAuthorize("hasAnyRole('020100', '020200')")
	@GetMapping("/api/surveys/{svId}/text-answer")
	@ResponseBody
	public ResponseEntity<ResponseDTO> viewSurveyTextAnswer(@PathVariable String svId){
		List<SurveyTextAnswerVO> textAnswer = this.surveyResultService.findSurveyTextAnswer(svId);
		Map<String, Object> jsonResult = new HashMap<>();
		jsonResult.put("result", textAnswer);
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), jsonResult));
	}

}
