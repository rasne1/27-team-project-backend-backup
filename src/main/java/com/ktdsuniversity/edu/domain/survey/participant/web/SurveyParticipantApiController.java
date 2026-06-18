package com.ktdsuniversity.edu.domain.survey.participant.web;


import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.survey.participant.service.SurveyParticipantService;
import com.ktdsuniversity.edu.domain.survey.participant.vo.response.SearchResultVO;

@Controller
public class SurveyParticipantApiController {

	@Autowired
	private SurveyParticipantService surveyParticipantService;
	
	@PreAuthorize("hasAnyRole('020100', '020200')")
	@GetMapping("/api/surveys/{svId}/participant")
	@ResponseBody
	public ResponseEntity<ResponseDTO> viewParticipant(@PathVariable String svId) {
		SearchResultVO searchResult = this.surveyParticipantService.findAllParticipant(svId);
		Map<String,Object> jsonResult = new HashMap<>();
		jsonResult.put("result", searchResult);
		
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), jsonResult));
	}
	
}
