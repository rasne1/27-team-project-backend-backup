package com.ktdsuniversity.edu.domain.user.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.admin.vo.AdminVO;
import com.ktdsuniversity.edu.domain.downloadhistory.vo.DownloadHistoryVO;
import com.ktdsuniversity.edu.domain.survey.info.vo.SurveyInfoVO;
import com.ktdsuniversity.edu.domain.user.vo.IpVO;
import com.ktdsuniversity.edu.domain.user.vo.PasswordChangeHistoryVO;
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
import com.ktdsuniversity.edu.domain.user.vo.response.QuestionUserVO;
import com.ktdsuniversity.edu.domain.user.vo.response.UserLoginInfoVO;

@Mapper
public interface UserDao {
	// 재현
	int insertUser(RegistVO registVO);

	int selectUserIdById(String id);

	int selectUserEmailByEmail(String email);

	List<UserVO> selectAllUser();

	// 범근
	List<UserVO> selectAllUserByFilter(SearchVO searchVO);

	int selectUserCount(SearchVO searchVO);

	UserVO selectMyUserInfo(String usrId);

	List<SurveyInfoVO> selectMySurveyHistory(String usrId);

	int updateMyUserInfo(UpdateMyInfoVO updateMyInfoVO);

	UserVO selectUserInfo(String usrPkId);

	int deleteUser(DeleteUserVO deleteUserVO);

	List<PasswordChangeHistoryVO> selectPasswordChangeHistory(String usrPkId);

	int updatePassword(UpdatePasswordVO updatePasswordVO);

	int updateMyPassword(UpdateMyPasswordVO updateMyPasswordVO);

	void insertPasswordChangeHistory(UpdatePasswordVO updatePasswordVO);

	int updateMyEmail(UpdateMyEmailVO updateMyEmailVO);

	int increaseMyPageFailCountById(String usrId);

	int selectMyPageFailCountById(String usrId);

	// 태완
	UserVO selectUserById(String id);

	List<String> selectUserRolesById(String id);

	IpVO selectIpInfoByIp(String clientIp);

	int resetIpFailCountByIp(String clientIp);

	int resetUserFailCountById(String usrId, String clientIp);

	int increaseUserFailCountById(String usrId);

	int updateUserBlockStateById(String usrId);

	int insertInitialLoginFailIpInfoByIp(String clientIp);

	int updateIpBlockTimeByIp(String clientIp);

	int updateStateToBlockByIp(String clientIp, int newFailCount);

	String findIdByIdInfo(FindIdRequestVO findIdRequestVO);

	String findPwdByPwdInfo(FindPasswordRequestVO findPasswordRequestVO);

	int updateIpFailCountByIp(String clientIp, int newFailCount);

	int updateUserPasswordAndResetFailCount(String usrPkId, String encPassword);

	int resetFindPwdIpFailCountByIp(String clientIp);

	int insertSMTP(String token, String usrPkId);

	int insertInitialPwdFindFailIpInfoByIp(String clientIp);

	int updateStateToFindPwdBlockByIp(String clientIp, int newFailCount);

	int updateFindPwdIpFailCountByIp(String clientIp, int newFailCount);

	UserLoginInfoVO selectUserLoginInfoById(String usrId);

	// 동훈
	List<String> selectAllUserEmail();
	List<String> selectEmailListByUserIds(List<String> userIds);

	// 현종
	QuestionUserVO selectQuestionUserById(String usrId);

	// 현석
	int insertDownloadHistory(DownloadHistoryVO history);

	AdminVO selectAdmPkIdByAdmId(String admId);
	
	

}
