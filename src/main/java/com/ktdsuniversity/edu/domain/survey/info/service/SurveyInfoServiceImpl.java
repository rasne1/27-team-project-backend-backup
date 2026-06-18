package com.ktdsuniversity.edu.domain.survey.info.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ktdsuniversity.edu.domain.survey.info.dao.SurveyInfoDao;
import com.ktdsuniversity.edu.domain.survey.info.vo.SurveyInfoVO;
import com.ktdsuniversity.edu.domain.survey.info.vo.request.SearchListVO;
import com.ktdsuniversity.edu.domain.survey.info.vo.request.SurveyCreateVO;
import com.ktdsuniversity.edu.domain.survey.info.vo.response.SearchResultVO;
import com.ktdsuniversity.edu.domain.survey.option.dao.SurveyOptionDao;
import com.ktdsuniversity.edu.domain.survey.option.vo.SurveyOptionVO;
import com.ktdsuniversity.edu.domain.survey.part.dao.SurveyPartDao;
import com.ktdsuniversity.edu.domain.survey.part.vo.SurveyPartVO;
import com.ktdsuniversity.edu.domain.survey.participant.dao.SurveyParticipantDao;
import com.ktdsuniversity.edu.domain.survey.question.dao.SurveyQuestionDao;
import com.ktdsuniversity.edu.domain.survey.question.vo.SurveyQuestionVO;
import com.ktdsuniversity.edu.domain.user.dao.UserDao;
import com.ktdsuniversity.edu.exception.ApiException;
import com.ktdsuniversity.edu.mail.EmailService;

import jakarta.validation.Valid;

@Service
public class SurveyInfoServiceImpl implements SurveyInfoService {

	private static final Logger logger = LoggerFactory.getLogger(SurveyInfoServiceImpl.class);

	@Autowired
	private SurveyInfoDao surveyInfoDao;
	@Autowired
	private SurveyQuestionDao surveyQuestionDao;
	@Autowired
	private SurveyOptionDao surveyOptionDao;
	@Autowired
	private UserDao userDao;
	@Autowired
	private EmailService emailService;
	@Autowired
	private SurveyParticipantDao surveyParticipantDao;
	@Autowired
	private SurveyPartDao surveyPartDao;

	@Override
	public SearchResultVO findAllBoard(SearchListVO searchListVO) {
		SearchResultVO result = new SearchResultVO();

		// 게시글 개수 조회. ==> 1
		int count = this.surveyInfoDao.selectSurveyCount(searchListVO);
		result.setCount(count);

		// 몇 개의 페이지가 필요한지 계산.
		searchListVO.computePagination(count);
		//
		// if (count == 0) {
		// return result;
		// }

		// 게시글 목록 조회. ==> [BoardVO]
		List<SurveyInfoVO> list = this.surveyInfoDao.selectSurveyList(searchListVO);
		result.setResult(list);

		return result;
	}

	@Override
	public SurveyInfoVO findOneSurvey(String svId) {
		return this.surveyInfoDao.selectSurveyOne(svId);
	}

	private boolean isBlank(String value) {
		return value == null || value.trim().isEmpty();
	}

	private boolean hasOptions(SurveyQuestionVO question) {
		return question.getEnvId().equals("050100")
				|| question.getEnvId().equals("050300");
	}

	@Transactional
	@Override
	public boolean createNewSurvey(@Valid SurveyCreateVO surveyCreateVO) {

		if (surveyCreateVO == null) {
			throw new RuntimeException("설문 등록 데이터가 없습니다.");
		}

		if (surveyCreateVO.getSurveyInfo() == null) {
			throw new RuntimeException("설문 기본정보가 없습니다.");
		}

		// 1. 설문 기본정보 INSERT
		// 여기서는 SurveyInfoVO가 아니라 SurveyCreateVO를 그대로 넘깁니다.
		int insertCount = this.surveyInfoDao.insertNewSurveyInfo(surveyCreateVO);

		if (insertCount != 1) {
			throw new RuntimeException("설문 기본정보 저장 실패");
		}

		// insertNewSurveyInfo의 selectKey로 생성된 설문 ID
		String svId = surveyCreateVO.getSurveyInfo().getSvId();

		if (isBlank(svId)) {
			throw new RuntimeException("설문 ID 생성 실패");
		}

		// 2. 설문 분야 INSERT
		List<SurveyPartVO> parts = surveyCreateVO.getParts();

		if (parts == null || parts.isEmpty()) {
			throw new RuntimeException("설문 분야 정보가 없습니다.");
		}

		for (int partIndex = 0; partIndex < parts.size(); partIndex++) {
			SurveyPartVO part = parts.get(partIndex);

			// SURVEY_PART는 SURVEY_INFO의 SV_ID를 FK로 가짐
			part.setSvId(svId);
			part.setPtOrder(partIndex + 1);

			insertCount = this.surveyPartDao.insertNewSurveyPart(part);

			if (insertCount != 1) {
				throw new RuntimeException("설문 분야 저장 실패");
			}

			// insertNewSurveyPart의 selectKey로 생성된 분야 ID
			String ptId = part.getPtId();

			if (isBlank(ptId)) {
				throw new RuntimeException("분야 ID 생성 실패");
			}

			// 3. 설문 질문 INSERT
			List<SurveyQuestionVO> questions = part.getQuestions();

			if (questions == null || questions.isEmpty()) {
				throw new RuntimeException("분야 안에 질문 정보가 없습니다.");
			}

			for (int questionIndex = 0; questionIndex < questions.size(); questionIndex++) {
				SurveyQuestionVO question = questions.get(questionIndex);

				// SURVEY_QUESTION은 SURVEY_PART의 PT_ID를 FK로 가짐
				question.setPtId(ptId);
				question.setQstOrder(questionIndex + 1);

				if (isBlank(question.getQstRequired())) {
					question.setQstRequired("Y");
				}

				insertCount = this.surveyQuestionDao.insertNewSurveyQuestion(question);

				if (insertCount != 1) {
					throw new RuntimeException("설문 질문 저장 실패");
				}

				// insertNewSurveyQuestion의 selectKey로 생성된 질문 ID
				String qstId = question.getQstId();

				if (isBlank(qstId)) {
					throw new RuntimeException("질문 ID 생성 실패");
				}

				// 4. 선택형 질문일 때만 선택지 INSERT
				if (hasOptions(question)) {
					List<SurveyOptionVO> options = question.getOptions();

					if (options == null || options.isEmpty()) {
						throw new RuntimeException("선택형 질문에는 선택지가 필요합니다.");
					}

					int savedOptionCount = 0;

					for (SurveyOptionVO option : options) {
						if (isBlank(option.getOptContent())) {
							continue;
						}

						// SURVEY_OPTION은 SURVEY_QUESTION의 QST_ID를 FK로 가짐
						option.setQstId(qstId);
						option.setOptOrder(savedOptionCount + 1);

						insertCount = this.surveyOptionDao.insertNewSurveyOption(option);

						if (insertCount != 1) {
							throw new RuntimeException("설문 선택지 저장 실패");
						}

						savedOptionCount++;
					}

					if (savedOptionCount == 0) {
						throw new RuntimeException("선택지를 하나 이상 입력해주세요.");
					}
				}
			}
		}

		return true;
	}

	@Transactional
	@Override
	public boolean modifyNewSurvey(@Valid SurveyCreateVO surveyCreateVO) {

		String svId = surveyCreateVO.getSurveyInfo().getSvId();

		int updateCount = this.surveyInfoDao.updateSurveyInfo(surveyCreateVO);

		if (updateCount != 1) {
			throw new RuntimeException("설문 기본정보 수정 실패");
		}

		this.surveyOptionDao.deleteOptionBySvId(svId);
		this.surveyQuestionDao.deleteQuestionBySvId(svId);
		this.surveyPartDao.deletePartBySvId(svId);

		List<SurveyPartVO> parts = surveyCreateVO.getParts();

		for (int partIndex = 0; partIndex < parts.size(); partIndex++) {

			SurveyPartVO part = parts.get(partIndex);

			part.setSvId(svId);
			part.setPtOrder(partIndex + 1);

			this.surveyPartDao.insertNewSurveyPart(part);

			String ptId = part.getPtId();

			for (int questionIndex = 0; questionIndex < part.getQuestions().size(); questionIndex++) {

				SurveyQuestionVO question = part.getQuestions().get(questionIndex);

				question.setPtId(ptId);
				question.setQstOrder(questionIndex + 1);

				this.surveyQuestionDao.insertNewSurveyQuestion(question);

				if (hasOptions(question)) {

					String qstId = question.getQstId();

					for (SurveyOptionVO option : question.getOptions()) {

						option.setQstId(qstId);

						this.surveyOptionDao.insertNewSurveyOption(option);
					}
				}
			}
		}

		return true;
	}

	@Override
	public boolean sendSurveyEmail(String svId, boolean sendToAll, List<String> userIds) {
		List<String> emailList;

		if (sendToAll) {
			emailList = this.userDao.selectAllUserEmail();
		} else {
			emailList = this.userDao.selectEmailListByUserIds(userIds);
		}
		for (String email : emailList) {
			this.emailService.sendSurveyInviteEmail(email, svId);
		}
		return true;
	}

	@Override
	public int findSurveySubmitCount(String svId) {
		return this.surveyInfoDao.selectSurveySubmitCount(svId);
	}

	@Override
	public boolean updateSurveyStatus(String svId, String svStatus) {
		return this.surveyInfoDao.updateSurveyStatus(svId, svStatus) == 1;
	}

	@Transactional
	@Override
	public boolean deleteOneSurvey(String svId) {

	    this.surveyInfoDao.deleteSurveyOptions(svId);
	    this.surveyInfoDao.deleteSurveyQuestions(svId);
	    this.surveyInfoDao.deleteSurveyParts(svId);
	    this.surveyInfoDao.deleteSurveyTargets(svId);
	    
	    int count = this.surveyInfoDao.deleteSurveyInfo(svId);
	    if (count == 0) {
	        throw new ApiException(HttpStatus.BAD_REQUEST.value(), "이미 삭제되었거나 존재하지 않는 설문입니다.");
	    }
	    
	    return true;

	}
	
	@Override
	public List<SurveyInfoVO> findSurveyListForExcel(SearchListVO searchListVO) {

	    int count = this.surveyInfoDao.selectSurveyCount(searchListVO);
	    searchListVO.computePagination(count);

	    return this.surveyInfoDao.selectSurveyList(searchListVO);
	}

}