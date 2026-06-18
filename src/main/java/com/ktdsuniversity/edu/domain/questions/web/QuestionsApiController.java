package com.ktdsuniversity.edu.domain.questions.web;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.questions.service.QuestionsService;
import com.ktdsuniversity.edu.domain.questions.vo.request.QuestionsWriteVO;
import com.ktdsuniversity.edu.domain.questions.vo.response.QuestionDetailVO;
import com.ktdsuniversity.edu.domain.questions.vo.response.QuestionSearchVO;
import com.ktdsuniversity.edu.domain.questions.vo.response.UserQuestionInqVO;
import com.ktdsuniversity.edu.exception.ApiException;
import com.ktdsuniversity.edu.security.authenticate.user.SecurityUser;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping("/api/question")
public class QuestionsApiController {

	@Autowired
	private QuestionsService questionsService;

	@PreAuthorize("isAuthenticated() and hasRole('020300')")
	@PostMapping("/write")
	public ResponseEntity<ResponseDTO> doWriteAction(
			@Valid @ModelAttribute QuestionsWriteVO writeVO,
			BindingResult bindingResult, Authentication authentication) {

		if (bindingResult.hasErrors()) {
			List<FieldError> errors = bindingResult.getFieldErrors();
			throw new ApiException(HttpStatus.BAD_REQUEST.value(),
					Map.of("message", "입력한 데이터가 부족합니다.", "errors", errors));
		}
		boolean isSuccess = this.questionsService.createNewQuestion(writeVO);
		Map<String, Object> createResponse = new HashMap<>();
		createResponse.put("result", isSuccess);
		return ResponseEntity
				.ok(new ResponseDTO(HttpStatus.OK.value(), createResponse));
	}

	@PreAuthorize("isAuthenticated()")
	@GetMapping("/questionDetail")
	public ResponseEntity<ResponseDTO> findQuestionAction(
			@NotBlank @RequestParam("qnaId") String qnaId,
			Authentication authentication) {
		SecurityUser requestRole = (SecurityUser) authentication.getPrincipal();
		String role = requestRole.getUserType();
		QuestionDetailVO result = this.questionsService
				.selectOneByquestionId(qnaId, role);
		return ResponseEntity
				.ok(new ResponseDTO(HttpStatus.OK.value(), result));
	}
	@PreAuthorize("hasRole('020200')")
	@ResponseBody
	@GetMapping("/admin/questions")
	public ResponseEntity<ResponseDTO> viewQuestionsList(
			QuestionSearchVO questionSearchVO) {

		int totalCount = this.questionsService
				.selectQuestionsCount(questionSearchVO);

		questionSearchVO.computePagination(totalCount);

		List<QuestionSearchVO> findResult = this.questionsService
				.findQuestionsList(questionSearchVO);

		Map<String, Object> result = new HashMap<>();
		result.put("list", findResult);
		result.put("pagination", questionSearchVO);

		return ResponseEntity
				.ok(new ResponseDTO(HttpStatus.OK.value(), result));
	}

	@PreAuthorize("isAuthenticated() and hasRole('020300')")
	@GetMapping("inq")
	public ResponseEntity<ResponseDTO> findQuestionUserInq(
			Authentication authentication) {
		SecurityUser target = (SecurityUser) authentication.getPrincipal();
		String targetId = target.getUserVO().getUsrId();
		List<UserQuestionInqVO> result = this.questionsService.findQuestionUserInqList(targetId);
		return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
	}
	
	@PreAuthorize("isAuthenticated() and hasRole('020300')")
	@PostMapping("delete")
	public ResponseEntity<ResponseDTO> deleteOneQuestion(@RequestParam("qnaId") String qnaId) {
		
		boolean isSuccess = this.questionsService.deleteQuestionOrAnswer(qnaId);
		
		if (!isSuccess) {
			return ResponseEntity
					.status(HttpStatus.BAD_REQUEST)
					.body(new ResponseDTO(HttpStatus.BAD_REQUEST.value(), "삭제할 수 없습니다."));
		}
		
		return ResponseEntity
				.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("message", "삭제되었습니다.")));
	}
}
