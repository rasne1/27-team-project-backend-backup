package com.ktdsuniversity.edu.domain.user.web;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.skill.vo.request.SkillListDTO;
import com.ktdsuniversity.edu.domain.user.vo.response.UserSkillResponseDTO;
import com.ktdsuniversity.edu.domain.user.service.UserSkillService;
import com.ktdsuniversity.edu.utils.AuthUtil;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.ktdsuniversity.edu.common.account.vo.response.LoginInfoVO;
import com.ktdsuniversity.edu.common.email.service.EmailService;
import com.ktdsuniversity.edu.common.email.vo.request.ChangePasswordVO;
import com.ktdsuniversity.edu.common.excel.service.ExcelDownloadService;
import com.ktdsuniversity.edu.domain.admin.vo.AdminVO;
import com.ktdsuniversity.edu.domain.downloadhistory.vo.DownloadHistoryVO;
import com.ktdsuniversity.edu.domain.user.service.UserService;
import com.ktdsuniversity.edu.domain.user.vo.UserVO;
import com.ktdsuniversity.edu.domain.user.vo.request.DeleteUserVO;
import com.ktdsuniversity.edu.domain.user.vo.request.FindIdRequestVO;
import com.ktdsuniversity.edu.domain.user.vo.request.FindPasswordRequestVO;
import com.ktdsuniversity.edu.domain.user.vo.request.RegistVO;
import com.ktdsuniversity.edu.domain.user.vo.request.SearchVO;
import com.ktdsuniversity.edu.domain.user.vo.request.UpdateMyEmailVO;
import com.ktdsuniversity.edu.domain.user.vo.request.UpdateMyInfoVO;
import com.ktdsuniversity.edu.domain.user.vo.request.UpdateMyPasswordVO;
import com.ktdsuniversity.edu.domain.user.vo.request.UpdatePasswordVO;
import com.ktdsuniversity.edu.domain.user.vo.response.FindIdResponseVO;
import com.ktdsuniversity.edu.domain.user.vo.response.FindPasswordResponseVO;
import com.ktdsuniversity.edu.domain.user.vo.response.QuestionUserVO;
import com.ktdsuniversity.edu.exception.ApiException;
import com.ktdsuniversity.edu.exception.BusinessAuthenticationException;
import com.ktdsuniversity.edu.exception.InvalidInputException;
import com.ktdsuniversity.edu.security.authenticate.user.SecurityUser;
import com.ktdsuniversity.edu.utils.excel.ExcelUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user")
public class UserApiController {

	@Autowired
	private UserService userService;

	@Autowired
	private UserSkillService userSkillService;

	@Autowired
	private EmailService emailService;

	@Autowired
	private ExcelDownloadService excelDownloadService;

	// 재현
	@PostMapping("/regist")
	public ResponseEntity<ResponseDTO> doRegist(@Valid RegistVO registVO, BindingResult bindingResult) {
		if (bindingResult.hasErrors()) {
			throw new ApiException(HttpStatus.OK.value(), bindingResult.getFieldError());
		}

		boolean registSuccess = this.userService.createUser(registVO);
		if (!registSuccess) {
			throw new ApiException(HttpStatus.OK.value(), Map.of("error", true, "message", "회원가입에 실패했습니다. 잠시 후 다시 시도해주세요."));
		}
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("error", false, "message", "회원가입에 실패했습니다. 잠시 후 다시 시도해주세요.")));
	}

	@GetMapping("/id/{id}")
	public ResponseEntity<ResponseDTO> checkIdDuplicate(@PathVariable String id) {
		int idCount = this.userService.selectUserIdById(id);
		if (idCount > 0) {
			throw new ApiException(HttpStatus.OK.value(), Map.of("error", true, "message", "이미 사용중인 아이디 입니다."));
		}
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("error", false, "message", "사용 가능한 아이디 입니다.")));
	}

	@GetMapping("/email/{email}")
	public ResponseEntity<ResponseDTO> checkEmailDuplicate(@PathVariable String email) {
		int emailCount = this.userService.selectUserEmailByEmail(email);
		if (emailCount > 0) {
			throw new ApiException(HttpStatus.OK.value(), Map.of("error", true, "message", "이미 사용중인 이메일 입니다."));
		}
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("error", false, "message", "사용 가능한 이메일 입니다.")));
	}

	// 현석
	@PreAuthorize("hasRole('020200')")
	@GetMapping("/excel/download")
	public ResponseEntity<?> downloadExcelFile(SearchVO searchVO, @RequestParam String reason,
			Authentication authentication) throws IOException {

		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
		AdminVO loginUser = securityUser.getAdminVO();
		String admId = loginUser.getAdmId();

		AdminVO admInfo = this.excelDownloadService.getAdmPkIdByAdmId(admId);

		DownloadHistoryVO history = new DownloadHistoryVO();
		history.setAdmPkId(admInfo.getAdmPkId());
		history.setDhReason(reason);
		history.setDhType("일반사용자");

		this.excelDownloadService.createDownloadHistory(history);

		int totalCount = this.userService.selectUserCount(searchVO);
		searchVO.setCurrentPage(1);
		searchVO.setPageSize(Math.max(totalCount, 1));
		searchVO.computePagination(totalCount);

		List<UserVO> userList = this.userService.selectAllUserByFilter(searchVO);

		Workbook workbook = ExcelUtil.createExcel(userList, UserVO.class, "사원");

		ByteArrayOutputStream out = new ByteArrayOutputStream();

		workbook.write(out);
		workbook.close();

		return ResponseEntity.status(HttpStatus.OK)
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=user.xlsx")
				.contentType(
						MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
				.body(out.toByteArray());
	}

	@GetMapping("/email/authentication/{email}")
	public ResponseEntity<?> sendAuthenticationCode(@PathVariable String email) {
		boolean sendSuccess = this.emailService.sendAuthenticationCode(email);
		return null;
	}

	@GetMapping("/my-skill")
	public ResponseEntity<ResponseDTO> getMySkill() {

		List<UserSkillResponseDTO> userSkillList = this.userSkillService.selectMySkillByUsrId(AuthUtil.getPkId());
		if (userSkillList.isEmpty()) {
			throw new ApiException(HttpStatus.NO_CONTENT.value(), "조회 결과가 없습니다.");
		}
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), userSkillList));
	}

	@PostMapping("/my-skill/update")
	public ResponseEntity<ResponseDTO> updateMySkill(@RequestBody SkillListDTO skillListDTO) {

		boolean isSuccess = this.userSkillService.insertMySkillByUsrId(AuthUtil.getPkId(), skillListDTO);
		if (!isSuccess) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "나의 스킬 업데이트를 실패했습니다.");
		}
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("message", "나의 스킬이 업데이트 되었습니다.")));
	}

	// 범근
	@PreAuthorize("hasAnyRole('020100', '020200')")
	@GetMapping("/list")
	public ResponseEntity<ResponseDTO> getUserList(SearchVO searchVO) {
		int totalCount = this.userService.selectUserCount(searchVO);
		searchVO.computePagination(totalCount);

		List<UserVO> users = this.userService.selectAllUserByFilter(searchVO);

		Map<String, Object> result = new HashMap<>();
		result.put("users", users);
		result.put("pagination", searchVO);
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
	}

	@PreAuthorize("hasRole('020300')")
	@GetMapping("/my-page")
	public ResponseEntity<ResponseDTO> getMyUserInfo(Authentication authentication) {
		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
		UserVO user = securityUser.getUserVO();
		UserVO result = this.userService.selectMyUserInfo(user.getUsrId());
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
	}

	@PreAuthorize("hasRole('020300')")
	@PostMapping("/my-page/password/check")
	public Map<String, Object> checkMyPagePassword(@RequestBody Map<String, String> passwordInfo,
			Authentication authentication) {
		String usrPassword = passwordInfo.get("usrPassword");

		if (usrPassword == null || usrPassword.isBlank()) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "비밀번호를 입력하세요.");
		}

		SecurityUser user = (SecurityUser) authentication.getPrincipal();
		return this.userService.checkMyPagePassword(user.getUsername(), usrPassword);
	}

	@PreAuthorize("hasRole('020300')")
	@PatchMapping("/my-page")
	public ResponseEntity<Map<String, Object>> updateMyUserInfo(@Valid @RequestBody UpdateMyInfoVO updateMyInfoVO,
			BindingResult bindingResult, Authentication authentication) {
		if (bindingResult.hasErrors()) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), bindingResult.getFieldError());
		}

		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
		UserVO user = securityUser.getUserVO();
		updateMyInfoVO.setUsrId(user.getUsrId());

		UserVO updateUser = this.userService.updateMyUserInfo(updateMyInfoVO);
		updateUser.setRoles(user.getRoles());

		Map<String, Object> response = new HashMap<>();
		response.put("user", updateUser);

		return ResponseEntity.ok(response);
	}

	@PreAuthorize("hasRole('020300')")
	@PatchMapping("/my-page/password")
	public boolean updateMyPassword(@Valid @RequestBody UpdateMyPasswordVO updateMyPasswordVO,
			BindingResult bindingResult, Authentication authentication) {
		if (bindingResult.hasErrors()) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), bindingResult.getFieldError());
		}

		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
		updateMyPasswordVO.setUsrId(securityUser.getUsername());

		return this.userService.updateMyPassword(updateMyPasswordVO);
	}

	@PreAuthorize("hasRole('020300')")
	@PatchMapping("/my-page/delete")
	public boolean deleteMyInfo(@Valid @RequestBody DeleteUserVO deleteUserVO, BindingResult bindingResult,
			Authentication authentication) {
		if (bindingResult.hasErrors()) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), bindingResult.getFieldError());
		}

		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
		UserVO user = securityUser.getUserVO();
		UserVO myUserInfo = this.userService.selectMyUserInfo(user.getUsrId());

		deleteUserVO.setUsrPkId(myUserInfo.getUsrPkId());
		deleteUserVO.setUsrModifyId(user.getUsrName());

		return this.userService.deleteUser(deleteUserVO);
	}

	@PreAuthorize("hasAnyRole('020100', '020200')")
	@GetMapping("/{usrPkId}")
	public UserVO getUserInfo(@PathVariable String usrPkId) {
		return this.userService.selectUserInfo(usrPkId);
	}

	@PreAuthorize("hasAnyRole('020100', '020200')")
	@PatchMapping("/{usrPkId}/delete")
	public boolean deleteUser(@PathVariable String usrPkId, @Valid @RequestBody DeleteUserVO deleteUserVO,
			BindingResult bindingResult, Authentication authentication) {

		if (bindingResult.hasErrors()) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), bindingResult.getFieldError());
		}

		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();

		deleteUserVO.setUsrPkId(usrPkId);
		deleteUserVO.setUsrModifyId(securityUser.getUsername());

		return this.userService.deleteUserByAdmin(deleteUserVO, securityUser.getAdminVO().getRoles());
	}

	@PreAuthorize("hasAnyRole('020100', '020200')")
	@PatchMapping("/{usrPkId}/password")
	public boolean updatePassword(@PathVariable String usrPkId, @Valid @RequestBody UpdatePasswordVO updatePasswordVO,
			BindingResult bindingResult, Authentication authentication) {

		if (bindingResult.hasErrors()) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), bindingResult.getFieldError());
		}

		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();

		updatePasswordVO.setUsrPkId(usrPkId);
		updatePasswordVO.setPchEditor(securityUser.getUsername());

		return this.userService.updatePassword(updatePasswordVO);
	}

	@PreAuthorize("hasRole('020300')")
	@PatchMapping("/my-page/email")
	public ResponseEntity<Map<String, Object>> updateMyEmail(@RequestBody UpdateMyEmailVO updateMyEmailVO,
			Authentication authentication) {
		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
		updateMyEmailVO.setUsrId(securityUser.getUsername());

		UserVO updateUser = this.userService.updateMyEmail(updateMyEmailVO);
		updateUser.setRoles(securityUser.getUserVO().getRoles());

		return ResponseEntity.ok(Map.of("user", updateUser));
	}

	// 태완
	@PreAuthorize("isAnonymous()")
	@PostMapping("/findId")
	public ResponseEntity<ResponseDTO> doFindId(@Valid @RequestBody FindIdRequestVO findIdRequestVO,
			BindingResult bindingResult) {
		if (bindingResult.hasErrors()) {
			throw new InvalidInputException("아이디 찾기 실패", HttpStatus.BAD_REQUEST, bindingResult.getFieldErrors());
		}
		FindIdResponseVO response = this.userService.findId(findIdRequestVO);

		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), response));
	}

	@PreAuthorize("isAnonymous()")
	@PostMapping("/findPassword")
	public ResponseEntity<ResponseDTO> doFindPassword(@Valid @RequestBody FindPasswordRequestVO findPasswordRequestVO,
			BindingResult bindingResult, HttpServletRequest request) {
		if (bindingResult.hasErrors()) {
			throw new InvalidInputException("비밀번호 찾기 실패", HttpStatus.BAD_REQUEST, bindingResult.getFieldErrors());
		}
		String clientIp = request.getRemoteAddr();
		FindPasswordResponseVO response = this.userService.findPassword(findPasswordRequestVO, clientIp);

		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), response));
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

		this.userService.resetPasswordByToken(changePasswordVO);

		return ResponseEntity
				.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("message", "비밀번호가 변경되었습니다. 새로운 비밀번호로 로그인해주세요")));
	}

	@PreAuthorize("isAuthenticated()")
	@GetMapping("/loginInfo")
	public ResponseEntity<ResponseDTO> doCheckLoginInfo(Authentication authentication) {
		if (authentication == null || !authentication.isAuthenticated()) {
			throw new InvalidInputException("인증정보가 유효하지 않습니다", HttpStatus.UNAUTHORIZED);
		}
		String usrId = authentication.getName();
		LoginInfoVO response = userService.getLoginInfoById(usrId);

		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), response));
	}

	// 현종
	@PreAuthorize("isAuthenticated()")
	@GetMapping("/userInfo")
	public ResponseEntity<ResponseDTO> findOneUserSmallInfo(Authentication authentication) {

		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
		String usrId = securityUser.getUserVO().getUsrId();

		QuestionUserVO result = this.userService.selectQuestionUser(usrId);

		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
	}

}
