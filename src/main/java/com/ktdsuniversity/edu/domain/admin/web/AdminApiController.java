package com.ktdsuniversity.edu.domain.admin.web;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ktdsuniversity.edu.common.account.vo.response.LoginInfoVO;
import com.ktdsuniversity.edu.common.email.service.EmailService;
import com.ktdsuniversity.edu.common.email.vo.request.ChangePasswordVO;
import com.ktdsuniversity.edu.common.excel.service.ExcelDownloadService;
import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.admin.service.AdminService;
import com.ktdsuniversity.edu.domain.admin.vo.AdminVO;
import com.ktdsuniversity.edu.domain.admin.vo.request.AdminSearchVO;
import com.ktdsuniversity.edu.domain.admin.vo.response.AdminSearchResultVO;
import com.ktdsuniversity.edu.domain.downloadhistory.vo.DownloadHistoryVO;
import com.ktdsuniversity.edu.domain.user.vo.UserVO;
import com.ktdsuniversity.edu.domain.user.vo.request.RegistVO;
import com.ktdsuniversity.edu.exception.BusinessAuthenticationException;
import com.ktdsuniversity.edu.exception.InvalidInputException;
import com.ktdsuniversity.edu.security.authenticate.user.SecurityUser;
import com.ktdsuniversity.edu.utils.excel.ExcelUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin")
public class AdminApiController {

	@Autowired
	private AdminService adminService;

	@Autowired
	private EmailService emailService;

	@Autowired
	private ExcelDownloadService excelDownloadService;

	// 태완
	@PreAuthorize("isAnonymous()")
	@GetMapping("/checkIp")
	public ResponseEntity<ResponseDTO> doCheckAdminIp(HttpServletRequest request) {
		String adminIp = request.getRemoteAddr();

		boolean isAllowed = adminService.isAllowedIp(adminIp);

		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("isAllowed", isAllowed)));
	}

	@PreAuthorize("isAnonymous()")
	@GetMapping("/changePassword")
	public ResponseEntity<ResponseDTO> doCheckToken(@RequestParam("token") String token) {
		this.emailService.validateAndGetToken(token);

		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("message", "유효한 토큰입니다.")));
	}

	@PreAuthorize("isAnonymous()")
	@PostMapping("/changePassword")
	public ResponseEntity<ResponseDTO> doChangePassword(@Valid @RequestBody ChangePasswordVO changePasswordVO,
			BindingResult bindingResult, HttpServletRequest request) {
		if (bindingResult.hasErrors()) {
			throw new InvalidInputException("비밀번호 변경 요청 데이터가 올바르지 않습니다.", HttpStatus.BAD_REQUEST,
					bindingResult.getFieldErrors());
		}
		if (!changePasswordVO.getPassword().equals(changePasswordVO.getPasswordCheck())) {
			throw new BusinessAuthenticationException("새 비밀번호와 비밀번호 확인 값이 일치하지 않습니다.", HttpStatus.BAD_REQUEST);
		}

		this.adminService.resetPasswordByToken(changePasswordVO);

		return ResponseEntity
				.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("message", "비밀번호가 변경되었습니다. 새로운 비밀번호로 로그인해주세요")));
	}

	@PreAuthorize("isAuthenticated()")
	@GetMapping("/loginInfo")
	public ResponseEntity<ResponseDTO> doCheckLoginInfo(Authentication authentication) {
		if (authentication == null || !authentication.isAuthenticated()) {
			throw new InvalidInputException("인증정보가 유효하지 않습니다", HttpStatus.UNAUTHORIZED);
		}
		String admId = authentication.getName();
		LoginInfoVO response = adminService.getLoginInfoById(admId);

		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), response));
	}

	@PreAuthorize("hasRole('020100')")
	@GetMapping("/management/regist-list")
	public ResponseEntity<ResponseDTO> getAdminRegistList() {
		List<RegistVO> list = this.adminService.getAdminRegistList();

		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("registList", list)));
	}

	@PreAuthorize("hasRole('020100')")
	@PostMapping("/management/approve/{arPkId}")
	public ResponseEntity<ResponseDTO> approveAdmin(@PathVariable String arPkId) {
		this.adminService.approveAdminRequest(arPkId);

		return ResponseEntity
				.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("message", "해당 관리자 가입 요청이 승인되어 정식 등록되었습니다.")));
	}

	@PreAuthorize("hasRole('020100')")
	@PostMapping("/management/reject/{arPkId}")
	public ResponseEntity<ResponseDTO> rejectAdmin(@PathVariable String arPkId) {
		this.adminService.rejectAdminRequest(arPkId);

		return ResponseEntity
				.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("message", "해당 관리자 가입 요청이 거부되어 삭제되었습니다.")));
	}

	// 범근
	@PreAuthorize("hasAnyRole('020100', '020200')")
	@GetMapping("/{admPkId}")
	public UserVO getAdminInfo(@PathVariable String admPkId) {
		return this.adminService.selectAdminInfo(admPkId);
	}

	@PreAuthorize("hasRole('020100')")
	@DeleteMapping("/{admPkId}")
	public boolean deleteAdmin(@PathVariable String admPkId, Authentication authentication) {

		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();

		return this.adminService.deleteAdmin(admPkId, securityUser.getUsername());
	}

	@PreAuthorize("hasAnyRole('020100', '020200')")
	@PatchMapping("/{admPkId}/password")
	public boolean updateAdminPassword(@PathVariable String admPkId, Authentication authentication) {
		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
		return this.adminService.updateAdminPassword(admPkId, securityUser.getUsername());
	}

	// 재현
	@PreAuthorize("hasRole('020100')")
	@PostMapping("/view")
	public ResponseEntity<ResponseDTO> viewAllAdmin(@RequestBody AdminSearchVO adminSearchVO) {
		List<AdminSearchResultVO> AdminList = this.adminService.selectAllAdmin(adminSearchVO);

		Map<String, Object> response = new HashMap<>();
		response.put("result", AdminList);
		response.put("pagination", adminSearchVO);

		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), response));
	}

	// 현석
	@PreAuthorize("hasRole('020100')")
	@GetMapping("/excel/download")
	public ResponseEntity<?> downloadExcelFile(AdminSearchVO adminSearchVO, @RequestParam String reason,
			Authentication authentication) throws IOException {

		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
		AdminVO loginUser = securityUser.getAdminVO();
		String admId = loginUser.getAdmId();

		AdminVO admInfo = this.excelDownloadService.getAdmPkIdByAdmId(admId);

		DownloadHistoryVO history = new DownloadHistoryVO();
		history.setAdmPkId(admInfo.getAdmPkId());
		history.setDhReason(reason);
		history.setDhType("관리자");

		this.excelDownloadService.createDownloadHistory(history);

		int totalCount = this.adminService.selectAdminCount(adminSearchVO);
		adminSearchVO.setCurrentPage(1);
		adminSearchVO.setPageSize(Math.max(totalCount, 1));
		adminSearchVO.computePagination(totalCount);

		List<AdminSearchResultVO> adminList = this.adminService.selectAllAdminByFilter(adminSearchVO);

		Workbook workbook = ExcelUtil.createExcel(adminList, AdminSearchResultVO.class, "관리자");

		ByteArrayOutputStream out = new ByteArrayOutputStream();

		workbook.write(out);
		workbook.close();

		return ResponseEntity.status(HttpStatus.OK)
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=user.xlsx")
				.contentType(
						MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
				.body(out.toByteArray());
	}

}
