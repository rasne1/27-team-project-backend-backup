package com.ktdsuniversity.edu.domain.survey.target.web;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.survey.target.service.TargetService;
import com.ktdsuniversity.edu.domain.survey.target.vo.TargetVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.request.SearchSurveyVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.response.SurveyResponseResultVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.request.SurveyTargetRequestVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.response.TargetSurveySearchResultVO;
import com.ktdsuniversity.edu.domain.user.vo.UserVO;
import com.ktdsuniversity.edu.exception.ApiException;
import com.ktdsuniversity.edu.security.authenticate.user.SecurityUser;

@Controller
public class TargetApiController {

	@Autowired
	private TargetService targetService;
	
	@GetMapping("/api/surveys/target")
    @ResponseBody
    public Map<String, Object> viewMemberSurveyList(SearchSurveyVO searchSurveyVO, Authentication authentication) {

        // 로그인한 사용자 ID
		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
		UserVO user = securityUser.getUserVO();
		String usrId = user.getUsrId();
		
        // 로그인 사용자의 설문 대상 목록만 조회하기 위해 SearchVO에 세팅
        searchSurveyVO.setUsrId(usrId);
        searchSurveyVO.setSvStatus("2");
        
        TargetSurveySearchResultVO searchResult = this.targetService.findMemberSurveyList(searchSurveyVO);
        
        return Map.of("result", searchResult, "pagination", searchSurveyVO);
    }
		
	@ResponseBody
	@PostMapping("/api/surveys/{svId}/target/cancel")
	public ResponseEntity<ResponseDTO> cancelSurveyTarget(
			@PathVariable String svId,
			Authentication authentication) {

		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
		UserVO user = securityUser.getUserVO();

		String usrId = user.getUsrId();

		TargetVO targetVO = new TargetVO();
		targetVO.setSvId(svId);
		targetVO.setUsrId(usrId);
		targetVO.setTrgtYn("C");

		boolean result = targetService.cancelSurveyTarget(targetVO);

		Map<String, Object> response = new HashMap<>();
		response.put("result", result);

		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), response));
	}

	@ResponseBody
	@PostMapping("/api/survey/targetRegist")
	public ResponseEntity<ResponseDTO> createSurveyTargets(@RequestBody SurveyTargetRequestVO requestVO) {
		boolean isSuccess = this.targetService.registerTargets(requestVO);

		Map<String, Object> response = new HashMap<>();
		if (isSuccess) {
			response.put("result", "success");
		} else {
			response.put("result", "fail");
		}
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), response));
	}

	@GetMapping("/api/surveys/target/{svId}/result")
	@ResponseBody
	public ResponseEntity<ResponseDTO> viewSurveyResponseResult(
	        @PathVariable String svId,
	        Authentication authentication) {

	    SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
	    UserVO user = securityUser.getUserVO();
	    String usrId = user.getUsrId();

	    SurveyResponseResultVO result = this.targetService.findSurveyResponseResult(svId, usrId);

	    if (result == null) {
	        throw new ApiException(HttpStatus.NOT_FOUND.value(), Map.of("message", "응답 결과를 찾을 수 없습니다."));
	    }

	    return ResponseEntity.ok(
	        new ResponseDTO(HttpStatus.OK.value(), Map.of("message", "응답 결과 조회 성공","result", result)
	        )
	    );
	}
	
}
