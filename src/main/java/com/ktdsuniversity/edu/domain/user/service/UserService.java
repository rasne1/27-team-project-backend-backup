package com.ktdsuniversity.edu.domain.user.service;

import java.util.List;
import java.util.Map;

import com.ktdsuniversity.edu.common.account.vo.response.LoginInfoVO;
import com.ktdsuniversity.edu.common.email.vo.request.ChangePasswordVO;
import com.ktdsuniversity.edu.domain.admin.vo.AdminVO;
import com.ktdsuniversity.edu.domain.downloadhistory.vo.DownloadHistoryVO;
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

public interface UserService {

	// 재현
	boolean createUser(RegistVO registVO);

	int selectUserIdById(String id);

	int selectUserEmailByEmail(String email);

	List<UserVO> selectAllUser();

	// 범근
	List<UserVO> selectAllUserByFilter(SearchVO searchVO);

	int selectUserCount(SearchVO searchVO);

	UserVO selectMyUserInfo(String usrId);

	UserVO updateMyUserInfo(UpdateMyInfoVO updateMyInfoVO);

	boolean updateMyPassword(UpdateMyPasswordVO updateMyPasswordVO);

	UserVO selectUserInfo(String usrPkId);

	boolean deleteUser(DeleteUserVO deleteUserVO);

	boolean deleteUserByAdmin(DeleteUserVO deleteUserVO, List<String> loginAdminRoles);

	boolean updatePassword(UpdatePasswordVO updatePasswordVO);

	UserVO updateMyEmail(UpdateMyEmailVO updateMyEmailVO);

	Map<String, Object> checkMyPagePassword(String usrId, String usrPassword);

	// 태완
	FindIdResponseVO findId(FindIdRequestVO findIdRequestVO);

	FindPasswordResponseVO findPassword(FindPasswordRequestVO findPasswordRequestVO, String clientIp);

	void resetPasswordByToken(ChangePasswordVO changePasswordVO);

	LoginInfoVO getLoginInfoById(String usrId);

	// 현종
	QuestionUserVO selectQuestionUser(String usrId);



}
