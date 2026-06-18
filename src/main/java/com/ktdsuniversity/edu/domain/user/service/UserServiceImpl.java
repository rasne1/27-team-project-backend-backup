package com.ktdsuniversity.edu.domain.user.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ktdsuniversity.edu.common.account.vo.response.LoginInfoVO;
import com.ktdsuniversity.edu.common.email.vo.request.ChangePasswordVO;
import com.ktdsuniversity.edu.common.email.vo.request.EmailAuthenticationVO;
import com.ktdsuniversity.edu.common.email.vo.response.SMTPTokenVO;
import com.ktdsuniversity.edu.domain.admin.dao.AdminDao;
import com.ktdsuniversity.edu.domain.user.dao.UserDao;
import com.ktdsuniversity.edu.domain.user.vo.IpVO;
import com.ktdsuniversity.edu.domain.user.vo.UserRole;
import com.ktdsuniversity.edu.domain.user.vo.UserVO;
import com.ktdsuniversity.edu.domain.user.vo.request.AdminRegistVO;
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
import com.ktdsuniversity.edu.domain.user.vo.response.UserLoginInfoVO;
import com.ktdsuniversity.edu.exception.ApiException;
import com.ktdsuniversity.edu.exception.BusinessAuthenticationException;
import com.ktdsuniversity.edu.handler.FileHandler;
import com.ktdsuniversity.edu.mail.EmailService;
import com.ktdsuniversity.edu.utils.PasswordUtil;

@Service
public class UserServiceImpl implements UserService {

	private static final String SUPER_ADMIN_ROLE = "020100";

	@Autowired
	private UserDao userDao;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private FileHandler fileHandler;

	@Autowired
	private EmailService emailService;

	@Autowired
	private AdminDao adminDao;

	@Autowired
	private com.ktdsuniversity.edu.common.email.service.EmailService authEmailService;

	// 재현
	@Transactional
	@Override
	public boolean createUser(RegistVO registVO) {
		String encodePassword = passwordEncoder.encode(registVO.getUsrPassword());
		registVO.setUsrPassword(encodePassword);

		String registRole = registVO.getRole();

		String roleCode = UserRole.formString(registVO.getRole()).getRoleCode();
		registVO.setRole(roleCode);

		String fileGroupId = this.fileHandler.uploadFile(registVO.getFileList());
		registVO.setFileGroupId(fileGroupId);

		int successCount = 0;
		try {
			if (UserRole.USER.name().equals(registRole)) {
				successCount = this.userDao.insertUser(registVO);
			} else if (UserRole.ADMIN.name().equals(registRole)) {
				int totalExistCount = this.adminDao.selectCountAdminAndRequest(registVO.getUsrId(),
						registVO.getUsrEmail());

				if (totalExistCount > 0) {
					throw new ApiException(HttpStatus.BAD_REQUEST.value(), "이미 사용 중이거나 가입 승인 대기 중인 ID 또는 이메일입니다.");
				}

				AdminRegistVO adminRequestVO = new AdminRegistVO();
				adminRequestVO.setAdmId(registVO.getUsrId());
				adminRequestVO.setAdmEmail(registVO.getUsrEmail());
				adminRequestVO.setAdmName(registVO.getUsrName());
				adminRequestVO.setAdmPassword(registVO.getUsrPassword());
				adminRequestVO.setAdmCompanyName(registVO.getUsrCompanyName());
				adminRequestVO.setFileGroupId(registVO.getFileGroupId());
				successCount = this.adminDao.insertAdminRegist(adminRequestVO);
			}
		} catch (Exception e) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "회원가입에 실패했습니다. 잠시후 다시 시도해주세요.");
		}
		return successCount == 1;
	}

	@Override
	public int selectUserIdById(String id) {
		int userIdCount = this.userDao.selectUserIdById(id);
		int adminIdCount = this.adminDao.selectAdminIdById(id);

		return userIdCount + adminIdCount;
	}

	@Override
	public int selectUserEmailByEmail(String email) {
		int userEmailCount = this.userDao.selectUserEmailByEmail(email);
		int adminEmailCount = this.adminDao.selectAdminEmailByEmail(email);
		return userEmailCount + adminEmailCount;
	}

	@Override
	public List<UserVO> selectAllUser() {
		return this.userDao.selectAllUser();
	}

	// 범근
	@Override
	public List<UserVO> selectAllUserByFilter(SearchVO searchVO) {
		return this.userDao.selectAllUserByFilter(searchVO);
	}

	@Override
	public UserVO selectMyUserInfo(String usrId) {
		UserVO user = this.userDao.selectMyUserInfo(usrId);

		if (user != null) {
			user.setSurveyHistory(this.userDao.selectMySurveyHistory(usrId));
			user.setPasswordChangeHistory(this.userDao.selectPasswordChangeHistory(user.getUsrPkId()));
		}

		return user;
	}

	@Transactional
	@Override
	public boolean updateMyPassword(UpdateMyPasswordVO updateMyPasswordVO) {
		UserVO targetUser = this.userDao.selectUserById(updateMyPasswordVO.getUsrId());

		if (targetUser == null) {
			throw new ApiException(HttpStatus.NOT_FOUND.value(), "존재하지 않는 사용자입니다.");
		}

		if (!this.passwordEncoder.matches(updateMyPasswordVO.getCurrentPassword(), targetUser.getUsrPassword())) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "현재 비밀번호가 일치하지 않습니다.");
		}

		String rawPassword = updateMyPasswordVO.getNewPassword();
		updateMyPasswordVO.setNewPassword(this.passwordEncoder.encode(rawPassword));

		int updateCount = this.userDao.updateMyPassword(updateMyPasswordVO);
		if (updateCount != 1) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "비밀번호를 변경하지 못했습니다.");
		}

		UpdatePasswordVO historyVO = new UpdatePasswordVO();
		historyVO.setUsrPkId(targetUser.getUsrPkId());
		historyVO.setPchEditor(updateMyPasswordVO.getUsrId());
		historyVO.setPchReason("본인 비밀번호 변경");
		this.userDao.insertPasswordChangeHistory(historyVO);

		return true;
	}

	@Transactional
	@Override
	public UserVO updateMyUserInfo(UpdateMyInfoVO updateMyInfoVO) {
		int updateCount = this.userDao.updateMyUserInfo(updateMyInfoVO);

		if (updateCount != 1) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "회원 정보를 수정하지 못했습니다.");
		}

		return this.userDao.selectMyUserInfo(updateMyInfoVO.getUsrId());
	}

	@Override
	public UserVO selectUserInfo(String usrPkId) {
		UserVO userInfo = this.userDao.selectUserInfo(usrPkId);
		if (userInfo == null) {
			throw new ApiException(HttpStatus.NOT_FOUND.value(), "존재하지 않는 사용자입니다.");
		}
		userInfo.setRoles(this.userDao.selectUserRolesById(userInfo.getUsrId()));
		userInfo.setPasswordChangeHistory(this.userDao.selectPasswordChangeHistory(usrPkId));
		return userInfo;
	}

	@Transactional
	@Override
	public boolean deleteUserByAdmin(DeleteUserVO deleteUserVO, List<String> loginAdminRoles) {
		UserVO deleteTargetUser = this.selectUserInfo(deleteUserVO.getUsrPkId());
		boolean loginUserIsSuperAdmin = loginAdminRoles != null && loginAdminRoles.contains(SUPER_ADMIN_ROLE);
		boolean targetUserIsSuperAdmin = deleteTargetUser.getRoles() != null
				&& deleteTargetUser.getRoles().contains(SUPER_ADMIN_ROLE);

		if (targetUserIsSuperAdmin && !loginUserIsSuperAdmin) {
			throw new ApiException(HttpStatus.FORBIDDEN.value(), "슈퍼 관리자 계정은 슈퍼 관리자만 삭제할 수 있습니다.");
		}

		return this.deleteUser(deleteUserVO);
	}

	@Transactional
	@Override
	public boolean deleteUser(DeleteUserVO deleteUserVO) {
		UserVO deleteTargetUser = this.userDao.selectUserInfo(deleteUserVO.getUsrPkId());
		int updateCount = this.userDao.deleteUser(deleteUserVO);
		if (updateCount != 1) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "이미 삭제되었거나 존재하지 않는 사용자입니다.");
		}

		this.emailService.sendDeleteNotification(deleteTargetUser.getUsrEmail(), deleteTargetUser.getUsrName(),
				deleteUserVO.getUsrDelReason());

		return true;
	}

	@Override
	public int selectUserCount(SearchVO searchVO) {
		return this.userDao.selectUserCount(searchVO);
	}

	@Override
	public boolean updatePassword(UpdatePasswordVO updatePasswordVO) {
		UserVO targetUser = this.userDao.selectUserInfo(updatePasswordVO.getUsrPkId());
		if (targetUser == null) {
			throw new ApiException(HttpStatus.NOT_FOUND.value(), "존재하지 않는 사용자입니다.");
		}

		String temporaryPassword = PasswordUtil.createTemporaryPassword();
		updatePasswordVO.setUsrPassword(this.passwordEncoder.encode(temporaryPassword));

		int updateCount = this.userDao.updatePassword(updatePasswordVO);
		if (updateCount != 1) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "비밀번호를 변경하지 못했습니다.");
		}

		this.userDao.insertPasswordChangeHistory(updatePasswordVO);

		this.emailService.sendPasswordChangeNotification(targetUser.getUsrEmail(), targetUser.getUsrId(),
				targetUser.getUsrName(), temporaryPassword, updatePasswordVO.getPchReason());

		return true;
	}

	@Transactional
	@Override
	public UserVO updateMyEmail(UpdateMyEmailVO updateMyEmailVO) {
		UserVO targetUser = this.userDao.selectUserById(updateMyEmailVO.getUsrId());

		if (targetUser == null) {
			throw new ApiException(HttpStatus.NOT_FOUND.value(), "존재하지 않는 사용자입니다.");
		}
		if (targetUser.getUsrEmail().equals(updateMyEmailVO.getUsrEmail())) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "현재 이메일과 동일합니다.");
		}
		if (this.selectUserEmailByEmail(updateMyEmailVO.getUsrEmail()) > 0) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "이미 사용 중인 이메일입니다.");
		}

		EmailAuthenticationVO authVO = new EmailAuthenticationVO();
		authVO.setEmail(updateMyEmailVO.getUsrEmail());
		authVO.setAuthCode(updateMyEmailVO.getAuthCode());
		this.authEmailService.checkAuthenticationCode(authVO);

		int updateCount = this.userDao.updateMyEmail(updateMyEmailVO);
		if (updateCount != 1) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "이메일을 변경하지 못했습니다.");
		}

		return this.userDao.selectMyUserInfo(updateMyEmailVO.getUsrId());
	}

	@Override
	public Map<String, Object> checkMyPagePassword(String usrId, String usrPassword) {
		UserVO user = this.userDao.selectUserById(usrId);

		if (this.passwordEncoder.matches(usrPassword, user.getUsrPassword())) {
			return Map.of("passwordMatched", true, "myPageFailCount", 0);
		}

		this.userDao.increaseMyPageFailCountById(usrId);

		int failCount = this.userDao.selectMyPageFailCountById(usrId);

		return Map.of("passwordMatched", false, "myPageFailCount", failCount);
	}

	// 태완
	@Override
	public void resetPasswordByToken(ChangePasswordVO changePasswordVO) {
		SMTPTokenVO smtpTokenVO = this.authEmailService.validateAndGetToken(changePasswordVO.getToken());

		String encPassword = passwordEncoder.encode(changePasswordVO.getPassword());
		String usrPkId = smtpTokenVO.getUsrPkId();

		this.userDao.updateUserPasswordAndResetFailCount(usrPkId, encPassword);
		this.authEmailService.expireToken(changePasswordVO.getToken());
	}

	@Override
	public FindIdResponseVO findId(FindIdRequestVO findIdRequestVO) {
		String originId = this.userDao.findIdByIdInfo(findIdRequestVO);

		if (originId == null) {
			return new FindIdResponseVO(false, "회원 정보를 찾을 수 없습니다.", null);
		}

		int len = originId.length();
		String maskedId = originId.substring(0, len - 2) + "**";
		return new FindIdResponseVO(true, "조회 성공", maskedId);
	}

	@Override
	public FindPasswordResponseVO findPassword(FindPasswordRequestVO findPasswordRequestVO, String clientIp) {
		IpVO ipInfo = this.userDao.selectIpInfoByIp(clientIp);
		if (ipInfo != null && "Y".equals(ipInfo.getIpPasswordFindBlockYn())) {
			LocalDateTime blockEndTime = ipInfo.getIpPasswordFindFailDate().plusMinutes(30);

			if (LocalDateTime.now().isBefore(blockEndTime)) {
				throw new BusinessAuthenticationException("해당 IP는 3회 연속 비밀번호 찾기 실패로 인해 30분간 이용이 제한됩니다.",
						HttpStatus.FORBIDDEN);
			}
		}
		String pkId = this.userDao.findPwdByPwdInfo(findPasswordRequestVO);

		if (pkId == null) {
			handleFindPasswordIpFailure(ipInfo, clientIp);
			return new FindPasswordResponseVO(false, "회원 정보를 찾을 수 없습니다.");
		}
		this.userDao.resetFindPwdIpFailCountByIp(clientIp);
		String token = UUID.randomUUID().toString();
		this.userDao.insertSMTP(token, pkId);

		this.authEmailService.sendPasswordResetEmail(findPasswordRequestVO.getUsrEmail(),
				findPasswordRequestVO.getUsrId(), "user", token);

		return new FindPasswordResponseVO(true, "입력하신 이메일로 비밀번호 변경 링크를 전송했습니다. 이메일을 확인해 주세요.");
	}

	private void handleFindPasswordIpFailure(IpVO ipInfo, String clientIp) {
		if (ipInfo == null) {
			this.userDao.insertInitialPwdFindFailIpInfoByIp(clientIp);
			return;
		}

		int newFailCount = ipInfo.getIpPasswordFindFailCount() + 1;

		if (newFailCount >= 3) {
			this.userDao.updateStateToFindPwdBlockByIp(clientIp, newFailCount);
			throw new BusinessAuthenticationException("비밀번호 찾기 3회 실패로 인해 해당 IP에서 30분간 찾기 기능이 차단됩니다.",
					HttpStatus.FORBIDDEN);
		} else {
			this.userDao.updateFindPwdIpFailCountByIp(clientIp, newFailCount);
		}
	}

	public LoginInfoVO getLoginInfoById(String usrId) {
		UserLoginInfoVO userLoginInfoVO = this.userDao.selectUserLoginInfoById(usrId);
		LoginInfoVO loginInfoVO = LoginInfoVO.fromUser(userLoginInfoVO);
		if (loginInfoVO == null) {
			throw new BusinessAuthenticationException("존재하지 않는 사용자 입니다.", HttpStatus.BAD_REQUEST);
		}
		return loginInfoVO;
	}

	// 최현종 1:1 문의 등록 시 유저정보 조회
	@Override
	public QuestionUserVO selectQuestionUser(String usrId) {
		QuestionUserVO result = this.userDao.selectQuestionUserById(usrId);
		return result;
	}

}
