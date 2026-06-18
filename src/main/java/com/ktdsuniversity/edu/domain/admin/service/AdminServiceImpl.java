package com.ktdsuniversity.edu.domain.admin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ktdsuniversity.edu.common.account.vo.response.LoginInfoVO;
import com.ktdsuniversity.edu.common.email.vo.request.ChangePasswordVO;
import com.ktdsuniversity.edu.common.email.vo.response.SMTPTokenVO;
import com.ktdsuniversity.edu.domain.admin.dao.AdminDao;
import com.ktdsuniversity.edu.domain.admin.vo.request.AdminSearchVO;
import com.ktdsuniversity.edu.domain.admin.vo.response.AdminLoginInfoVO;
import com.ktdsuniversity.edu.domain.admin.vo.response.AdminSearchResultVO;
import com.ktdsuniversity.edu.domain.admin.vo.response.AnswerAdminVO;
import com.ktdsuniversity.edu.domain.user.vo.UserVO;
import com.ktdsuniversity.edu.domain.user.vo.request.AdminRegistVO;
import com.ktdsuniversity.edu.domain.user.vo.request.RegistVO;
import com.ktdsuniversity.edu.exception.ApiException;
import com.ktdsuniversity.edu.exception.BusinessAuthenticationException;
import com.ktdsuniversity.edu.mail.EmailService;
import com.ktdsuniversity.edu.utils.PasswordUtil;

@Service
public class AdminServiceImpl implements AdminService {

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private EmailService emailService;

	@Autowired
	private AdminDao adminDao;

	@Autowired
	private com.ktdsuniversity.edu.common.email.service.EmailService authEmailService;

	// 태완
	@Override
	public boolean isAllowedIp(String adminIp) {
		int result = this.adminDao.selectByAdminIp(adminIp);
		return result > 0 ? true : false;
	}

	@Override
	public void resetPasswordByToken(ChangePasswordVO changePasswordVO) {
		SMTPTokenVO smtpTokenVO = this.authEmailService.validateAndGetToken(changePasswordVO.getToken());

		String encPassword = passwordEncoder.encode(changePasswordVO.getPassword());
		String admPkId = smtpTokenVO.getAdmPkId();

		this.adminDao.updateAdminPasswordAndResetFailCount(admPkId, encPassword);
		this.authEmailService.expireToken(changePasswordVO.getToken());
	}

	@Override
	public LoginInfoVO getLoginInfoById(String admId) {
		AdminLoginInfoVO userLoginInfoVO = this.adminDao.selectAdminLoginInfoById(admId);
		LoginInfoVO loginInfoVO = LoginInfoVO.fromAdmin(userLoginInfoVO);
		if (loginInfoVO == null) {
			throw new BusinessAuthenticationException("존재하지 않는 사용자 입니다.", HttpStatus.BAD_REQUEST);
		}
		return loginInfoVO;
	}

	@Override
	public List<RegistVO> getAdminRegistList() {
		return this.adminDao.selectAdminRegistList();
	}

	@Transactional
	@Override
	public void approveAdminRequest(String arPkId) {
		AdminRegistVO registInfo = this.adminDao.selectAdminRegistByArPkId(arPkId);
		if (registInfo == null) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "존재하지 않거나 이미 처리된 가입 신청입니다.");
		}

		RegistVO deliveryVO = new RegistVO();
		deliveryVO.setUsrId(registInfo.getAdmId());
		deliveryVO.setUsrEmail(registInfo.getAdmEmail());
		deliveryVO.setUsrName(registInfo.getAdmName());
		deliveryVO.setUsrPassword(registInfo.getAdmPassword());
		deliveryVO.setUsrCompanyName(registInfo.getAdmCompanyName());
		deliveryVO.setFileGroupId(registInfo.getFileGroupId());
		deliveryVO.setRole("020200");

		int insertCount = this.adminDao.insertAdmin(deliveryVO);
		if (insertCount != 1) {
			throw new ApiException(HttpStatus.INTERNAL_SERVER_ERROR.value(), "정식 관리자 등록 중 오류가 발생했습니다.");
		}

		int deleteCount = this.adminDao.deleteAdminRegistByArPkId(arPkId);
		if (deleteCount != 1) {
			throw new ApiException(HttpStatus.INTERNAL_SERVER_ERROR.value(), "가입 대기 데이터 삭제 중 오류가 발생했습니다.");
		}
	}

	@Transactional
	@Override
	public void rejectAdminRequest(String arPkId) {
		int deleteCount = this.adminDao.deleteAdminRegistByArPkId(arPkId);
		if (deleteCount != 1) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "존재하지 않거나 이미 삭제된 가입 신청입니다.");
		}
	}

	// 범근
	@Override
	public UserVO selectAdminInfo(String admPkId) {
		UserVO adminInfo = this.adminDao.selectAdminInfo(admPkId);

		if (adminInfo == null) {
			throw new ApiException(HttpStatus.NOT_FOUND.value(), "존재하지 않는 관리자입니다.");
		}

		adminInfo.setRoles(this.adminDao.selectAdminRolesById(adminInfo.getUsrId()));

		return adminInfo;
	}

	@Transactional
	@Override
	public boolean deleteAdmin(String admPkId, String loginAdminId) {
		final String SUPER_ADMIN_ROLE = "020100";
		UserVO deleteTargetAdmin = this.selectAdminInfo(admPkId);

		if (deleteTargetAdmin.getUsrId().equals(loginAdminId)) {
			throw new ApiException(HttpStatus.FORBIDDEN.value(), "자기 자신은 삭제할 수 없습니다.");
		}

		boolean targetUserIsSuperAdmin = deleteTargetAdmin.getRoles() != null
				&& deleteTargetAdmin.getRoles().contains(SUPER_ADMIN_ROLE);

		if (targetUserIsSuperAdmin) {
			throw new ApiException(HttpStatus.FORBIDDEN.value(), "슈퍼 관리자 계정은 삭제할 수 없습니다.");
		}

		this.adminDao.deleteAdminIpByAdmPkId(admPkId);

		int deleteCount = this.adminDao.deleteAdminById(admPkId);
		if (deleteCount != 1) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "관리자를 삭제하지 못했습니다.");
		}

		return true;
	}

	// 현종
	@Override
	public AnswerAdminVO selectAnswerAdminInfo(String admId) {
		return this.adminDao.selectAdminAnswerInfo(admId);
	}

	@Override
	public boolean updateAdminPassword(String admPkId, String loginAdminId) {
		UserVO targetAdmin = this.selectAdminInfo(admPkId);

		if (targetAdmin.getUsrId().equals(loginAdminId)) {
			throw new ApiException(HttpStatus.FORBIDDEN.value(), "본인 계정의 비밀번호는 초기화할 수 없습니다.");

		}

		String temporaryPassword = PasswordUtil.createTemporaryPassword();
		String encodedPassword = this.passwordEncoder.encode(temporaryPassword);

		int updateCount = this.adminDao.updateAdminPassword(admPkId, encodedPassword);
		if (updateCount != 1) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "관리자 비밀번호를 초기화하지 못했습니다.");
		}

		this.emailService.sendPasswordChangeNotification(targetAdmin.getUsrEmail(), targetAdmin.getUsrId(),
				targetAdmin.getUsrName(), temporaryPassword, "관리자 요청에 의한 비밀번호 초기화");

		return true;
	}

	// 재현
	@Override
	public List<AdminSearchResultVO> selectAllAdmin(AdminSearchVO adminSearchVO) {
		int adminCount = this.adminDao.selectAdminCountByFilter(adminSearchVO);

		adminSearchVO.computePagination(adminCount);
		if (adminCount == 0) {
			return null;
		}

		return this.adminDao.selectAllAdminByFilter(adminSearchVO);
	}

	// 현석
	@Override
	public int selectAdminCount(AdminSearchVO adminSearchVO) {
		return this.adminDao.selectAdminCountByFilter(adminSearchVO);
	}

	@Override
	public List<AdminSearchResultVO> selectAllAdminByFilter(AdminSearchVO adminSearchVO) {
		return this.adminDao.selectAllAdminByFilter(adminSearchVO);
	}

}
