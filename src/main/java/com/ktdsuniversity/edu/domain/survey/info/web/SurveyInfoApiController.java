package com.ktdsuniversity.edu.domain.survey.info.web;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.survey.info.service.SurveyInfoService;
import com.ktdsuniversity.edu.domain.survey.info.vo.SurveyInfoVO;
import com.ktdsuniversity.edu.domain.survey.info.vo.request.SearchListVO;
import com.ktdsuniversity.edu.domain.survey.info.vo.request.SurveyCreateVO;
import com.ktdsuniversity.edu.domain.survey.info.vo.response.SearchResultVO;
import com.ktdsuniversity.edu.security.authenticate.user.SecurityUser;
import com.ktdsuniversity.edu.utils.excel.ExcelUtil;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@Controller
public class SurveyInfoApiController {

	@Autowired
	private SurveyInfoService surveyInfoService;

	// 관리자 - 설문 목록
	@PreAuthorize("hasAnyRole('020100', '020200')")
	@GetMapping("/api/surveys")
	@ResponseBody
	public ResponseEntity<ResponseDTO> viewListPage(SearchListVO searchListVO) {

		SearchResultVO searchResult = this.surveyInfoService.findAllBoard(searchListVO);

		Map<String, Object> jsonResult = new HashMap<>();
		jsonResult.put("result", searchResult);
		jsonResult.put("pagination", searchListVO);
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), jsonResult));
	}

	@PreAuthorize("hasAnyRole('020100', '020200')")
	@GetMapping("/api/surveys/{svId}")
	@ResponseBody
	public Map<String, Object> viewSurveyDetail(@PathVariable String svId) {
		SurveyInfoVO surveyDetail = this.surveyInfoService.findOneSurvey(svId);
		int cntSbmt = this.surveyInfoService.findSurveySubmitCount(svId);
		surveyDetail.setCntSbmtId(cntSbmt);
		Map<String, Object> jsonResult = new HashMap<>();
		jsonResult.put("result", surveyDetail);
		return jsonResult;
	}

	// 설문 저장
	@PreAuthorize("hasRole('020200')")
	@ResponseBody
	@PostMapping("/api/surveys/create")
	public Map<String, Boolean> doWriteAction(
			@RequestBody @Valid SurveyCreateVO surveyCreateVO,
			Authentication authentication) {

		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
		String adminId = securityUser.getUsername();

		surveyCreateVO.getSurveyInfo().setSvCreatorId(adminId);

		boolean createResult = this.surveyInfoService.createNewSurvey(surveyCreateVO);

		return Map.of("result", createResult);
	}

	@PostMapping("/api/surveys/{svId}/send-email")
	@ResponseBody
	public ResponseEntity<ResponseDTO> sendSurveyEmail(
			@PathVariable String svId,
			@RequestParam(defaultValue = "false") boolean sendToAll,
			@RequestBody List<String> userIds) {

		boolean result = this.surveyInfoService.sendSurveyEmail(svId, sendToAll, userIds);

		Map<String, Object> jsonResult = new HashMap<>();
		jsonResult.put("result", result);
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), jsonResult));
	}

	@PatchMapping("/api/surveys/{svId}/status")
	@ResponseBody
	public ResponseEntity<ResponseDTO> updateSurveyStatus(
			@PathVariable String svId,
			@RequestBody Map<String, String> body) {
		String svStatus = body.get("svStatus");
		boolean result = this.surveyInfoService.updateSurveyStatus(svId, svStatus);
		Map<String, Object> jsonResult = new HashMap<>();
		jsonResult.put("result", result);
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), jsonResult));
	}

	@PreAuthorize("hasAnyRole('020100', '020200')")
	@DeleteMapping("/api/surveys/{svId}")
	@ResponseBody
	public ResponseEntity<ResponseDTO> doDeleteSurvey(@PathVariable String svId) {
		boolean deleteResult = this.surveyInfoService.deleteOneSurvey(svId);
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), deleteResult));
	}

	@PreAuthorize("hasRole('020200')")
	@ResponseBody
	@PutMapping("/api/surveys/{svId}")
	public Map<String, Boolean> doUpdateAction(
			@PathVariable String svId,
			@RequestBody @Valid SurveyCreateVO surveyCreateVO,
			Authentication authentication) {

		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
		String adminId = securityUser.getUsername();

		surveyCreateVO.getSurveyInfo().setSvId(svId);
		surveyCreateVO.getSurveyInfo().setSvCreatorId(adminId);

		boolean updateResult = this.surveyInfoService.modifyNewSurvey(surveyCreateVO);

		return Map.of("result", updateResult);
	}
	
	@PreAuthorize("hasAnyRole('020100', '020200')")
	@GetMapping("/api/surveys/excel")
	public void downloadSurveyExcel(SearchListVO searchListVO, HttpServletResponse response) throws IOException {

	    List<SurveyInfoVO> list = this.surveyInfoService.findSurveyListForExcel(searchListVO);

	    response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
	    response.setHeader("Content-Disposition", "attachment; filename=survey_list.xlsx");

	    org.apache.poi.ss.usermodel.Workbook workbook = ExcelUtil.createExcel(list, SurveyInfoVO.class, "설문목록");
	    workbook.write(response.getOutputStream());
	    workbook.close();
	}

}
