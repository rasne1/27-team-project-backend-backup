package com.ktdsuniversity.edu.domain.loginhistory.web;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ktdsuniversity.edu.common.excel.service.ExcelDownloadService;
import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.admin.vo.AdminVO;
import com.ktdsuniversity.edu.domain.downloadhistory.vo.DownloadHistoryVO;
import com.ktdsuniversity.edu.domain.loginhistory.service.LoginHistoryService;
import com.ktdsuniversity.edu.domain.loginhistory.vo.request.LoginHistorySearchVO;
import com.ktdsuniversity.edu.domain.loginhistory.vo.response.LoginHistoryListVO;
import com.ktdsuniversity.edu.domain.loginhistory.vo.response.SearchResultVO;
import com.ktdsuniversity.edu.security.authenticate.user.SecurityUser;
import com.ktdsuniversity.edu.utils.excel.ExcelUtil;

@RestController
@RequestMapping("/api/login-history")
public class LoginHistoryApiController {

	@Autowired
	private LoginHistoryService loginHistoryService;

	@Autowired
	private ExcelDownloadService excelDownloadService;

	@PreAuthorize("hasAnyRole('020100', '020200')")
	@GetMapping("")
	public ResponseEntity<ResponseDTO> getLoginHistory(LoginHistorySearchVO loginHistorySearchVO) {
		SearchResultVO searchResult = this.loginHistoryService.searchLoginHistory(loginHistorySearchVO);

		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), searchResult));
	}

	@PreAuthorize("hasAnyRole('020100', '020200')")
	@GetMapping("/excel/download")
	public ResponseEntity<?> downloadLoginHistoryExcel(LoginHistorySearchVO searchVO, @RequestParam String reason,
			Authentication authentication) throws IOException {

		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
		AdminVO loginUser = securityUser.getAdminVO();
		String admId = loginUser.getAdmId();

		AdminVO admInfo = this.excelDownloadService.getAdmPkIdByAdmId(admId);

		DownloadHistoryVO history = new DownloadHistoryVO();
		history.setAdmPkId(admInfo.getAdmPkId());
		history.setDhReason(reason);
		history.setDhType("로그인이력");

		this.excelDownloadService.createDownloadHistory(history);

		int totalCount = this.loginHistoryService.selectLoginHistoryCount(searchVO);
		searchVO.setCurrentPage(1);
		searchVO.setPageSize(Math.max(totalCount, 1));
		searchVO.computePagination(totalCount);

		List<LoginHistoryListVO> historyList = this.loginHistoryService.selectAllLoginHistoryByFilter(searchVO);

		Workbook workbook = ExcelUtil.createExcel(historyList, LoginHistoryListVO.class, "로그인 이력");

		ByteArrayOutputStream out = new ByteArrayOutputStream();
		workbook.write(out);
		workbook.close();

		return ResponseEntity.status(HttpStatus.OK)
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=login_history.xlsx")
				.contentType(
						MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
				.body(out.toByteArray());
	}
}
