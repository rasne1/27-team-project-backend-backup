package com.ktdsuniversity.edu.domain.admin.service;

import java.util.List;

import com.ktdsuniversity.edu.common.account.vo.response.LoginInfoVO;
import com.ktdsuniversity.edu.common.email.vo.request.ChangePasswordVO;
import com.ktdsuniversity.edu.domain.admin.vo.request.AdminSearchVO;
import com.ktdsuniversity.edu.domain.admin.vo.response.AdminSearchResultVO;
import com.ktdsuniversity.edu.domain.admin.vo.response.AnswerAdminVO;
import com.ktdsuniversity.edu.domain.user.vo.UserVO;
import com.ktdsuniversity.edu.domain.user.vo.request.RegistVO;

public interface AdminService {

	// 태완
	boolean isAllowedIp(String adminIp);

	void resetPasswordByToken(ChangePasswordVO changePasswordVO);

	LoginInfoVO getLoginInfoById(String admId);

	UserVO selectAdminInfo(String admPkId);

	boolean deleteAdmin(String admPkId, String loginAdminId);

	AnswerAdminVO selectAnswerAdminInfo(String admId);

	boolean updateAdminPassword(String admPkId, String loginAdminId);

	List<RegistVO> getAdminRegistList();

	void approveAdminRequest(String arPkId);

	void rejectAdminRequest(String arPkId);

	// 재현
	List<AdminSearchResultVO> selectAllAdmin(AdminSearchVO adminSearchVO);

	int selectAdminCount(AdminSearchVO adminSearchVO);

	List<AdminSearchResultVO> selectAllAdminByFilter(AdminSearchVO adminSearchVO);

}
