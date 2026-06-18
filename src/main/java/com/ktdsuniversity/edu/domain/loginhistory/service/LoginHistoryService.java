package com.ktdsuniversity.edu.domain.loginhistory.service;

import java.util.List;

import com.ktdsuniversity.edu.domain.loginhistory.vo.request.LoginHistorySearchVO;
import com.ktdsuniversity.edu.domain.loginhistory.vo.response.LoginHistoryListVO;
import com.ktdsuniversity.edu.domain.loginhistory.vo.response.SearchResultVO;

public interface LoginHistoryService {

	SearchResultVO searchLoginHistory(LoginHistorySearchVO loginHistorySearchVO);

	int selectLoginHistoryCount(LoginHistorySearchVO searchVO);

	List<LoginHistoryListVO> selectAllLoginHistoryByFilter(LoginHistorySearchVO searchVO);

}
