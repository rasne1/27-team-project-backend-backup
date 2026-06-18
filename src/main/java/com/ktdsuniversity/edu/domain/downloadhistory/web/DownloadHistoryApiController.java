package com.ktdsuniversity.edu.domain.downloadhistory.web;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.downloadhistory.service.DownloadHistoryService;
import com.ktdsuniversity.edu.domain.downloadhistory.vo.DownloadHistoryVO;

@RestController
@RequestMapping("/api")
public class DownloadHistoryApiController {

	@Autowired
	private DownloadHistoryService downloadHistoryService;

	
	@PreAuthorize("hasAnyRole('020100', '020200','020300')")
	@GetMapping("/view/history")
	public ResponseEntity<ResponseDTO> getDownloadHistory(DownloadHistoryVO downloadHistoryVO) {
		int totalCount = this.downloadHistoryService.selectHistoryCount(downloadHistoryVO);
		downloadHistoryVO.computePagination(totalCount);

		List<DownloadHistoryVO> history = this.downloadHistoryService.selectAllHistoryByFilter(downloadHistoryVO);

		Map<String, Object> result = new HashMap<>();
		result.put("history", history);
		result.put("pagination", downloadHistoryVO);
		
		return ResponseEntity.ok( new ResponseDTO(HttpStatus.OK.value(), result));
	}

	
}
