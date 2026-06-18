package com.ktdsuniversity.edu.domain.questions.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.ktdsuniversity.edu.domain.answer.dao.AnswerDao;
import com.ktdsuniversity.edu.domain.answer.vo.AnswerVO;
import com.ktdsuniversity.edu.domain.file.dao.FileDao;
import com.ktdsuniversity.edu.domain.file.service.FileService;
import com.ktdsuniversity.edu.domain.file.vo.FileVO;
import com.ktdsuniversity.edu.domain.questions.dao.QuestionsDao;
import com.ktdsuniversity.edu.domain.questions.vo.request.QuestionsWriteVO;
import com.ktdsuniversity.edu.domain.questions.vo.response.QuestionDetailVO;
import com.ktdsuniversity.edu.domain.questions.vo.response.QuestionSearchVO;
import com.ktdsuniversity.edu.domain.questions.vo.response.UserQuestionInqVO;
import com.ktdsuniversity.edu.domain.user.dao.UserDao;
import com.ktdsuniversity.edu.domain.user.vo.response.QuestionUserVO;
import com.ktdsuniversity.edu.exception.ApiException;
import com.ktdsuniversity.edu.handler.FileHandler;

@Service
public class QuestionsServiceImpl implements QuestionsService {

	@Autowired
	private QuestionsDao questionsDao;

	@Autowired
	private AnswerDao answerDao;

	@Autowired
	private FileHandler fileHandler;

	@Autowired
	private UserDao userDao;
	
	@Autowired
	private FileDao fileDao;
	
	@Autowired
	private FileService fileService;

	@Transactional
	@Override
	public boolean createNewQuestion(QuestionsWriteVO writeVO) {

		List<MultipartFile> qnaFiles = writeVO.getQnaFiles();
		if (qnaFiles != null && !qnaFiles.isEmpty()) {
			String fileGroupId = this.fileHandler.uploadFile(qnaFiles);
			writeVO.setFileGroupId(fileGroupId);
		}

		int successCount = this.questionsDao.insertNewQuestion(writeVO);

		if (successCount != 1) {
			throw new ApiException(HttpStatus.INTERNAL_SERVER_ERROR.value(),
					Map.of("message", "문의 등록에 실패했습니다."));
		}

		return true;
	}

	@Transactional(readOnly = true)
	@Override
	public QuestionDetailVO selectOneByquestionId(String qnaId, String role) {

		QuestionDetailVO resultData = this.questionsDao
				.selectQuestionById(qnaId);
		if (resultData == null) {
			throw new ApiException(HttpStatus.NOT_FOUND.value(),
					Map.of("message", "해당 문의를 찾을 수 없습니다."));
		}

		List<AnswerVO> answerList = this.answerDao
				.selectAnswerByQnaIdList(qnaId);
		resultData.setAnswerCount(this.answerDao.selectAnswerCount(qnaId));
		resultData.setAnswerList(answerList);
		resultData.setNowRole(role);

		return resultData;

	}
	
	@Transactional(readOnly = true)
	@Override
	public List<QuestionSearchVO> findQuestionsList(
			QuestionSearchVO questionSearchVO) {
		List<QuestionSearchVO> questions = this.questionsDao
				.findQuestionsList(questionSearchVO);

		return questions;
	}
	
	@Transactional(readOnly = true)
	@Override
	public int selectQuestionsCount(QuestionSearchVO questionSearchVO) {
		return this.questionsDao.selectQuestionsCount(questionSearchVO);
	}
	
	@Transactional(readOnly = true)
	@Override
	public List<UserQuestionInqVO> findQuestionUserInqList(String targetId) {

		QuestionUserVO targetPkId = this.userDao
				.selectQuestionUserById(targetId);
		
		if (targetPkId == null) {
			throw new ApiException(
					HttpStatus.NOT_FOUND.value(), 
					Map.of("message", "사용자 정보를 찾을 수 없습니다.")
			);
		}

		return this.questionsDao.findQuestionUserInq(targetPkId.getUsrPkId());
	}
	
	@Transactional
	@Override
	public boolean deleteQuestionOrAnswer(String qnaId) {
		
		QuestionDetailVO detail = this.questionsDao.selectQuestionById(qnaId);
		
		if(detail == null) {
			throw new ApiException(HttpStatus.NOT_FOUND.value(), "삭제할 수 없는 문의입니다.");
		}
		
		int answerCount = this.answerDao.selectAnswerCount(qnaId); 
		
		if (answerCount > 0) {
			return false;
		}
		
		String fileGroupId = detail.getFileGroupId();
		if(fileGroupId != null && !fileGroupId.isBlank()) {
			List<FileVO> filesToDelete = this.fileDao.selectFilesByGroupId(fileGroupId);
			
			this.fileService.deletePhysicalFiles(filesToDelete);
	        this.fileDao.deleteFilesByGroupId(fileGroupId);
	        this.fileDao.deleteFileGroup(fileGroupId);
		}
		
		return this.questionsDao.deleteOneQuestion(qnaId) > 0;
	}

}
