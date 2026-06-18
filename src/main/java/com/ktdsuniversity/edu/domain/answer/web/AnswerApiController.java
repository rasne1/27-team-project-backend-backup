package com.ktdsuniversity.edu.domain.answer.web;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.answer.service.AnswerService;
import com.ktdsuniversity.edu.domain.answer.vo.AnswerVO;
import com.ktdsuniversity.edu.domain.answer.vo.request.AnswerWriteVO;
import com.ktdsuniversity.edu.exception.ApiException;
import com.ktdsuniversity.edu.security.authenticate.user.SecurityUser;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/answer")
public class AnswerApiController {

	@Autowired
	private AnswerService answerService;

	@PreAuthorize("isAuthenticated()")
	@PostMapping("/write")
	public ResponseEntity<ResponseDTO> doWriteAnswer(
			@Valid @ModelAttribute AnswerWriteVO answerWriteVO,
			BindingResult bindingResult, Authentication authentication) {

		if (bindingResult.hasErrors()) {
			List<FieldError> errors = bindingResult.getFieldErrors();
			throw new ApiException(HttpStatus.BAD_REQUEST.value(),
					Map.of("message", "입력한 데이터가 부족합니다.", "errors", errors));
		}

		SecurityUser usrInfo = (SecurityUser) authentication.getPrincipal();

		String targetId = usrInfo.getUsername();
		String targetRole = usrInfo.getUserType();

		AnswerVO result = this.answerService.createNewAnswer(answerWriteVO,
				targetId, targetRole);

		return ResponseEntity
				.ok(new ResponseDTO(HttpStatus.OK.value(), result));
	}
}