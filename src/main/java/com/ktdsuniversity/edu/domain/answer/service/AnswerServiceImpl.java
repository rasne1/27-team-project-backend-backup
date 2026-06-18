package com.ktdsuniversity.edu.domain.answer.service;

import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.ktdsuniversity.edu.domain.admin.service.AdminService;
import com.ktdsuniversity.edu.domain.admin.vo.response.AnswerAdminVO;
import com.ktdsuniversity.edu.domain.answer.dao.AnswerDao;
import com.ktdsuniversity.edu.domain.answer.vo.AnswerVO;
import com.ktdsuniversity.edu.domain.answer.vo.request.AnswerWriteVO;
import com.ktdsuniversity.edu.domain.questions.dao.QuestionsDao;
import com.ktdsuniversity.edu.domain.questions.vo.response.QuestionDetailVO;
import com.ktdsuniversity.edu.domain.user.service.UserService;
import com.ktdsuniversity.edu.domain.user.vo.response.QuestionUserVO;
import com.ktdsuniversity.edu.exception.ApiException;
import com.ktdsuniversity.edu.handler.FileHandler;
import com.ktdsuniversity.edu.mail.EmailService;

@Service
public class AnswerServiceImpl implements AnswerService {

	@Autowired
	private AnswerDao answerDao;

	@Autowired
	private QuestionsDao questionsDao;

	@Autowired
	private FileHandler fileHandler;

	@Autowired
	private EmailService emailService;

	@Autowired
	private UserService userService;

	@Autowired
	private AdminService adminService;

	@Transactional
	@Override
	public AnswerVO createNewAnswer(AnswerWriteVO answerWriteVO,
			String targetId, String targetRole) {

		List<MultipartFile> ansFiles = answerWriteVO.getAnsFiles();
		if (ansFiles != null && !ansFiles.isEmpty()) {
			String fileGroupId = this.fileHandler.uploadFile(ansFiles);
			answerWriteVO.setFileGroupId(fileGroupId);
		}

		QuestionDetailVO detailData = this.questionsDao
				.selectQuestionById(answerWriteVO.getQnaId());
		if (detailData == null) {
			throw new ApiException(HttpStatus.NOT_FOUND.value(),
					Map.of("message", "존재하지 않는 문의글입니다."));
		}

		if (targetRole == null) {
			throw new ApiException(HttpStatus.INTERNAL_SERVER_ERROR.value(),
					Map.of("message", "알 수 없는 오류, 관리자에게 문의하세요"));
		}

		if ("USER".equals(targetRole)) {
			QuestionUserVO usrData = this.userService
					.selectQuestionUser(targetId);
			answerWriteVO.setAnsName(usrData.getUsrName());
			answerWriteVO.setUsrPkId(usrData.getUsrPkId());
		} else if ("ADMIN".equals(targetRole)) {
			AnswerAdminVO adInfo = this.adminService
					.selectAnswerAdminInfo(targetId);
			answerWriteVO.setAnsName(adInfo.getAdmName());
			answerWriteVO.setAdmPkId(adInfo.getAdmPkId());
		}

		int createCount = this.answerDao.insertNewAnswer(answerWriteVO);

		if (createCount == 1) {
			if ("N".equals(detailData.getQnaState())
					&& "ADMIN".equals(targetRole)) {
				this.questionsDao
						.updateCompleteQuestionState(answerWriteVO.getQnaId());
			} else if ("Y".equals(detailData.getQnaState())) {
				this.questionsDao
						.updateWaitQuestionState(answerWriteVO.getQnaId());
			}

			AnswerVO resultData = this.answerDao
					.selectAnswerbyAnsId(answerWriteVO.getAnsId());
			if (resultData != null) {
				resultData.setWriteRole(targetRole);
			}

			if ("ADMIN".equals(targetRole)) {
				String targetEmail = detailData.getUsrEmail();
				String title = "%s 님께서 문의하신 내용이 답변 되었습니다."
						.formatted(detailData.getQnaName());
				String ansContent = StringEscapeUtils.escapeHtml4(answerWriteVO.getAnsContent());
				String qnaContent = StringEscapeUtils.escapeHtml4(detailData.getQnaContent());
				this.emailService.sendAdminNotification(targetEmail, title,
						qnaContent, ansContent, answerWriteVO.getAnsName());
			}

			return resultData;
		}

		throw new ApiException(HttpStatus.INTERNAL_SERVER_ERROR.value(),
				Map.of("message", "답변 등록에 실패했습니다. 입력 정보를 확인해주세요."));
	}
}