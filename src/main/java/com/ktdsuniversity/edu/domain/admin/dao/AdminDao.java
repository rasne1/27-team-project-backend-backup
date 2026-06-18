package com.ktdsuniversity.edu.domain.admin.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.admin.vo.AdminVO;
import com.ktdsuniversity.edu.domain.admin.vo.request.AdminSearchVO;
import com.ktdsuniversity.edu.domain.admin.vo.response.AdminLoginInfoVO;
import com.ktdsuniversity.edu.domain.admin.vo.response.AdminSearchResultVO;
import com.ktdsuniversity.edu.domain.admin.vo.response.AnswerAdminVO;
import com.ktdsuniversity.edu.domain.user.vo.IpVO;
import com.ktdsuniversity.edu.domain.user.vo.UserVO;
import com.ktdsuniversity.edu.domain.user.vo.request.AdminRegistVO;
import com.ktdsuniversity.edu.domain.user.vo.request.RegistVO;

@Mapper
public interface AdminDao {

	// 태완
	int selectByAdminIp(String adminIp);

	List<String> selectAdminRolesById(String username);

	IpVO selectIpInfoByIp(String adminIp);

	int resetIpFailCountByIp(String adminIp);

	int resetUserFailCountById(String usrId, String adminIp);

	int increaseUserFailCountById(String usrId);

	AdminVO selectUserById(String usrId);

	int updateUserBlockStateById(String usrId);

	int insertInitialIpInfoByIp(String adminIp);

	int updateIpBlockTimeByIp(String adminIp);

	int updateStateToBlockByIp(String adminIp, int newFailCount);

	int updateIpFailCountByIp(String adminIp, int newFailCount);

	int insertSMTP(String token, String admPkId);

	int updateAdminPasswordAndResetFailCount(String admPkId, String encPassword);

	AdminLoginInfoVO selectAdminLoginInfoById(String admId);

	UserVO selectAdminInfo(String admPkId);

	void deleteAdminIpByAdmPkId(String admPkId);

	int deleteAdminById(String admPkId);

	AnswerAdminVO selectAdminAnswerInfo(String admId);

	int updateAdminPassword(String admPkId, String encodedPassword);

	int selectCountAdminAndRequest(String admId, String admEmail);

	int insertAdminRegist(AdminRegistVO adminRegistVO);

	List<RegistVO> selectAdminRegistList();

	AdminRegistVO selectAdminRegistByArPkId(String arPkId);

	int deleteAdminRegistByArPkId(String arPkId);

	// 재현
	int insertAdmin(RegistVO registVO);

	int selectAdminIdById(String id);

	int selectAdminEmailByEmail(String email);

	int selectAdminCountByFilter(AdminSearchVO adminSearchVO);

	List<AdminSearchResultVO> selectAllAdminByFilter(AdminSearchVO adminSearchVO);

	AdminVO selectAdmPkIdByAdmId(String admId);

}
