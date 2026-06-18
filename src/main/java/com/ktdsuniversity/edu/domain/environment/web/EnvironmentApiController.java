package com.ktdsuniversity.edu.domain.environment.web;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.environment.service.EnvironmentService;
import com.ktdsuniversity.edu.domain.environment.vo.EnvironmentVO;
import com.ktdsuniversity.edu.domain.environment.vo.response.QuestionEnvVO;

@RestController
public class EnvironmentApiController {

	@Autowired
	private EnvironmentService environmentService;

	// 상위 그룹 조회
	@PreAuthorize("isAuthenticated() and hasAnyRole('020100')")
	@GetMapping("/api/environment/parent")
	public Map<String, Object> getParentList() {

		List<EnvironmentVO> list = environmentService.getParentList();

		Map<String, Object> result = new HashMap<>();

		result.put("result", list);

		return result;

	}

	// 하위 그룹 조회
	@PreAuthorize("isAuthenticated() and hasAnyRole('020100')")
	@GetMapping("/api/environment/list/{envParentId}")
	public Map<String, Object> getChildList(@PathVariable String envParentId) {

		List<EnvironmentVO> list = environmentService.getChildList(envParentId);

		Map<String, Object> result = new HashMap<>();

		result.put("result", list);

		return result;
	}

	// 특정 하위 분류 조회
	@PreAuthorize("isAuthenticated() and hasAnyRole('020100')")
	@GetMapping("/api/environment/{envId}")
	public Map<String, Object> getEnvironment(@PathVariable String envId) {

		EnvironmentVO environment = environmentService.getEnvironmentById(envId);

		Map<String, Object> result = new HashMap<>();

		result.put("result", environment);

		return result;
	}
	
	//현종 
	@PreAuthorize("isAuthenticated()")
	@GetMapping("/api/environment/envList")
	public ResponseEntity<ResponseDTO> findAllEnvList(){
		List<QuestionEnvVO> result = this.environmentService.selectEnvList();
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
	}

	// 환경 변수 추가
	@PreAuthorize("isAuthenticated() and hasAnyRole('020100')")
	@PostMapping("/api/environment")
	public Map<String, Object> createEnvironment(@RequestBody EnvironmentVO environmentVO) {
		
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

	    String loginUserId = authentication.getName();

	    environmentVO.setUsrCreateId(loginUserId);

		boolean createResult = environmentService.createEnvironment(environmentVO);

		Map<String, Object> result = new HashMap<>();

		result.put("result", createResult);

		return result;
	}
	
	// 환경 변수 수정
	@PreAuthorize("isAuthenticated() and hasAnyRole('020100')")
	@PatchMapping("/api/environment/{envId}")
	public Map<String, Object> updateEnvironment(
	        @PathVariable String envId,
	        @RequestBody EnvironmentVO environmentVO) {

	    Authentication authentication =
	            SecurityContextHolder.getContext().getAuthentication();

	    String loginUserId = authentication.getName();

	    environmentVO.setEnvId(envId);

	    environmentVO.setUsrModifyId(loginUserId);

	    boolean updateResult =
	            environmentService.updateEnvironment(environmentVO);

	    Map<String, Object> result = new HashMap<>();

	    result.put("result", updateResult);

	    return result;
	}

	// 재현
	// TODO 예외처리 확인
	@GetMapping("/api/environment/tree/{rootEnvId}")
	public ResponseEntity<ResponseDTO> selectEnvironmentTreeByRootId(@PathVariable String rootEnvId) {
		List<EnvironmentVO> environmentTree = this.environmentService.selectEnvironmentTreeByRootId(rootEnvId);
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of( "result", environmentTree)));
	}

}
