package com.ktdsuniversity.edu.domain.loginhistory.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.loginhistory.vo.LoginHistoryVO;
import com.ktdsuniversity.edu.domain.loginhistory.vo.request.LoginHistorySearchVO;
import com.ktdsuniversity.edu.domain.loginhistory.vo.response.LoginHistoryListVO;

@Mapper
public interface LoginHistoryDao {

	int insertLoginHistory(LoginHistoryVO loginHistoryVO);

	int selectLoginHistoryCount(LoginHistorySearchVO loginHistorySearchVO);

	List<LoginHistoryListVO> selectLoginHistoryList(LoginHistorySearchVO loginHistorySearchVO);

	List<LoginHistoryListVO> selectAllLoginHistoryByFilter(LoginHistorySearchVO searchVO);
}
