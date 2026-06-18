package com.ktdsuniversity.edu.domain.faq.web;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.admin.vo.AdminVO;
import com.ktdsuniversity.edu.domain.environment.vo.EnvironmentVO;
import com.ktdsuniversity.edu.domain.faq.service.FaqService;
import com.ktdsuniversity.edu.domain.faq.vo.request.FaqSearchVO;
import com.ktdsuniversity.edu.domain.faq.vo.request.FaqUpdateVO;
import com.ktdsuniversity.edu.domain.faq.vo.request.FaqWriteVO;
import com.ktdsuniversity.edu.exception.ApiException;
//import com.ktdsuniversity.edu.questions.vo.QuestionsVO;
import com.ktdsuniversity.edu.security.authenticate.user.SecurityUser;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api")
public class FaqApiController {
	
	@Autowired
	private FaqService faqService;
	
	@PreAuthorize("hasRole('020300')")
	@GetMapping("/faq/{envId}")
	public ResponseEntity<ResponseDTO> viewFaqList(@PathVariable String envId, FaqSearchVO faqSearchVO) {
		faqSearchVO.setEnvId(envId);
		int totalCount = this.faqService.selectFaqCount(faqSearchVO);
		faqSearchVO.computePagination(totalCount);
		List<FaqSearchVO> findResult = this.faqService.findFaqByCategoryId(faqSearchVO);
		
		Map<String,Object> result = new HashMap<>();
		
		result.put("list", findResult);
		result.put("pagination", faqSearchVO);
		
		
		return ResponseEntity.ok( new ResponseDTO(HttpStatus.OK.value(), result));
	}
	@PreAuthorize("hasRole('020300')")
	@GetMapping("/faq/user/list")
	public ResponseEntity<ResponseDTO> viewFaqAllList(FaqSearchVO faqSearchVO){
		
		List<FaqSearchVO> result = this.faqService.findAllList(faqSearchVO);
		
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
	}
	@PreAuthorize("hasRole('020200')")
	@GetMapping("/admin/faq/{envId}")
	public ResponseEntity<ResponseDTO> viewAdminFaqList(@PathVariable String envId, FaqSearchVO faqSearchVO){
		faqSearchVO.setEnvId(envId);
		int totalCount = this.faqService.selectFaqAdminCount(faqSearchVO);
		faqSearchVO.computePagination(totalCount);
		
		List<FaqSearchVO> findResult = this.faqService.findAdminFaqByCategoryId(faqSearchVO);
		
		Map<String,Object> result = new HashMap<>();
		result.put("list", findResult);
		result.put("pagination", faqSearchVO);
		
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
	}
	@PreAuthorize("hasRole('020200')")
	@GetMapping("/admin/faq/all/{envId}")
	public ResponseEntity<ResponseDTO> viewAdminFaqAllList(@PathVariable String envId) {
		
		List<FaqSearchVO> result = this.faqService.findAdminFaqAllList(envId);
			
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
	}
	
	@PreAuthorize("hasRole('020200')")
	@PostMapping("/admin/faq/display/{faqId}")
	public ResponseEntity<ResponseDTO> registerFaq(@PathVariable String faqId) {
		boolean result = this.faqService.registFaqByFaqId(faqId);
		
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
		
	}
	
	@PreAuthorize("hasRole('020200')")
	@PostMapping("/admin/faq/write")
	public ResponseEntity<ResponseDTO> doWriteAction(@Valid FaqWriteVO faqWriteVO, BindingResult bindingResult ){
		
		if(bindingResult.hasErrors()) {
			throw new ApiException( HttpStatus.BAD_REQUEST.value(),"입력을 해주세요");
		}
		
		boolean result =this.faqService.createAdminFaq(faqWriteVO);
	
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
	}
	@PreAuthorize("hasRole('020200')")
	@PostMapping("/admin/faq/update/{faqId}")
	public ResponseEntity<ResponseDTO> doUpdateActionById(@PathVariable String faqId, FaqUpdateVO faqUpdateVO){
		
		faqUpdateVO.setFqId(faqId);
		
		boolean result =this.faqService.updateAdminFaq(faqUpdateVO);
			
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
	}
	
	@PreAuthorize("hasRole('020200')")
	@PostMapping("/admin/faq/delete/{faqId}")
	public ResponseEntity<ResponseDTO> deleteFaqAction(@PathVariable String faqId) {
		boolean result = this.faqService.deleteAdminFaq(faqId);
			
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
	}
	
	@PreAuthorize("hasRole('020200')")
	@PostMapping("/admin/faq/alldelete/{envId}")
	public ResponseEntity<ResponseDTO> deleteAllFaqByCategoryId(@PathVariable String envId) {
		boolean result = this.faqService.alldeleteAdminFaq(envId);
			
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
	}
	
	@PreAuthorize("hasRole('020300')")
	@GetMapping("/faq/categoryList")
	public ResponseEntity<ResponseDTO> viewCategoryList(@RequestParam String envParentId){
		
		List<EnvironmentVO> result= this.faqService.findCategoryList(envParentId);
		
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
		
	}
	@PreAuthorize("hasRole('020200')")
	@PostMapping("/admin/faq/write/category")
	public ResponseEntity<ResponseDTO> doWriteCategory(@RequestBody EnvironmentVO environmentVO,Authentication authentication ){
		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal(); 
		AdminVO loginUser = securityUser.getAdminVO();
		String user =loginUser.getAdmId();
		environmentVO.setUsrCreateId(user);
		
		boolean result =this.faqService.createCategory(environmentVO);
			
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
	}
	@PreAuthorize("hasRole('020200')")
	@PostMapping("/admin/faq/delete/category/{envId}")
	public ResponseEntity<ResponseDTO> deleteCategoryByEnvId(@PathVariable String envId,@RequestParam String envParentId ){
		boolean  result=this.faqService.deleteCategory(envId, envParentId);
		
		 return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
		
	}
	

}
