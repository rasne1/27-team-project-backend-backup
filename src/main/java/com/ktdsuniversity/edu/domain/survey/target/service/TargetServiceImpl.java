package com.ktdsuniversity.edu.domain.survey.target.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ktdsuniversity.edu.domain.survey.target.dao.TargetDao;
import com.ktdsuniversity.edu.domain.survey.target.vo.TargetVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.request.SearchSurveyVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.response.SurveyResponseOptionVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.response.SurveyResponsePartVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.response.SurveyResponseQuestionVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.response.SurveyResponseResultRowVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.response.SurveyResponseResultVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.request.SurveyTargetRequestVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.response.TargetSurveyListVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.response.TargetSurveySearchResultVO;
import com.ktdsuniversity.edu.exception.ApiException;

@Service
public class TargetServiceImpl implements TargetService {

	@Autowired
	private TargetDao targetDao;

	@Override
	public TargetSurveySearchResultVO findMemberSurveyList(SearchSurveyVO searchSurveyVO) {

		TargetSurveySearchResultVO result = new TargetSurveySearchResultVO();

		int searchCount = this.targetDao.selectMemberSurveyListCount(searchSurveyVO);
	    result.setCount(searchCount);
	    searchSurveyVO.computePagination(searchCount);

	    if (searchCount == 0) {
	    	result.setResult(List.of());
	        return result;
	    }

		List<TargetSurveyListVO> searchResult = this.targetDao.selectMemberSurveyList(searchSurveyVO);

		result.setResult(searchResult);

		return result;
	}

	@Override
	@Transactional
	public boolean cancelSurveyTarget(TargetVO targetVO) {

		TargetVO targetResultVO = targetDao.selectSurveyTarget(targetVO);
		if (targetResultVO == null) {
			throw new RuntimeException("설문 대상자가 아닙니다.");
		}
		if (targetResultVO.getTrgtYn().equals("C")) {
			throw new RuntimeException("이미 응답 취소된 설문입니다.");
		}
		if (!targetResultVO.getTrgtYn().equals("Y")) {
			throw new RuntimeException("응답 완료된 설문만 취소할 수 있습니다.");
		}
		targetVO.setTrgtYn("C");

		targetDao.updateTargetYn(targetVO);

		return true;
	}

	@Transactional
	@Override
	public boolean registerTargets(SurveyTargetRequestVO requestVO) {
		int insertCount = this.targetDao.insertSurveyTargets(requestVO);
		if (insertCount == 0) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "선택한 대상자가 존재하지 않습니다.");
		}
		return true;
	}

	private String convertQuestionType(String qstTypeEnvId) {
	    if (qstTypeEnvId.equals("050100")) {
	        return "scale";
	    }

	    if (qstTypeEnvId.equals("050200")) {
	        return "text";
	    }

	    if (qstTypeEnvId.equals("050300")) {
	        return "choice";
	    }

	    return "unknown";
	}
	
	@Override
	public SurveyResponseResultVO findSurveyResponseResult(String svId, String usrId) {

	    if (svId == null || svId.isBlank()) {
	        throw new RuntimeException("설문 ID가 없습니다.");
	    }

	    if (usrId == null || usrId.isBlank()) {
	        throw new RuntimeException("사용자 ID가 없습니다.");
	    }

	    SurveyResponseResultRowVO surveyResponseResultRowVO = new SurveyResponseResultRowVO();
	    surveyResponseResultRowVO.setSvId(svId);
	    surveyResponseResultRowVO.setUsrId(usrId);

	    List<SurveyResponseResultRowVO> rows =
	            this.targetDao.selectSurveyResponseResult(surveyResponseResultRowVO);

	    if (rows == null || rows.isEmpty()) {
	        throw new RuntimeException("조회 가능한 설문 응답 결과가 없습니다.");
	    }

	    SurveyResponseResultRowVO firstRow = rows.get(0);

	    if (firstRow == null) {
	        throw new RuntimeException("설문 응답 결과 데이터가 올바르지 않습니다.");
	    }

	    if (firstRow.getSvId() == null || firstRow.getSvId().isBlank()) {
	        throw new RuntimeException("설문 정보가 올바르지 않습니다.");
	    }

	    SurveyResponseResultVO result = new SurveyResponseResultVO();

	    result.setSvId(firstRow.getSvId());
	    result.setSvTitle(firstRow.getSvTitle());
	    result.setSvSubTitle(firstRow.getSvSubTitle());
	    result.setSvOverview(firstRow.getSvOverview());
	    result.setResponseStatus("응답완료");
	    result.setSubmitDate(firstRow.getSbmtDate());

	    if (firstRow.getSvStartDate() != null && firstRow.getSvEndDate() != null) {
	        result.setSurveyPeriod(firstRow.getSvStartDate() + " ~ " + firstRow.getSvEndDate());
	    } else {
	        result.setSurveyPeriod("");
	    }

	    Map<String, SurveyResponsePartVO> partMap = new LinkedHashMap<>();
	    Map<String, SurveyResponseQuestionVO> questionMap = new LinkedHashMap<>();

	    for (SurveyResponseResultRowVO row : rows) {

	        if (row == null) {
	            throw new RuntimeException("설문 응답 상세 데이터가 올바르지 않습니다.");
	        }

	        if (row.getPtId() == null || row.getPtId().isBlank()) {
	            throw new RuntimeException("설문 분야 정보가 올바르지 않습니다.");
	        }

	        if (row.getQstId() == null || row.getQstId().isBlank()) {
	            throw new RuntimeException("설문 질문 정보가 올바르지 않습니다.");
	        }

	        SurveyResponsePartVO part = partMap.get(row.getPtId());

	        if (part == null) {
	            part = new SurveyResponsePartVO();
	            part.setPtId(row.getPtId());
	            part.setPtTitle(row.getPtTitle());
	            part.setPtOrder(row.getPtOrder());
	            part.setQuestions(new ArrayList<>());

	            partMap.put(row.getPtId(), part);
	        }

	        SurveyResponseQuestionVO question = questionMap.get(row.getQstId());

	        if (question == null) {
	            question = new SurveyResponseQuestionVO();
	            question.setQstId(row.getQstId());
	            question.setQstOrder(row.getQstOrder());
	            question.setQstContent(row.getQstContent());
	            question.setQstRequired(row.getQstRequired());
	            question.setQstType(convertQuestionType(row.getQstTypeEnvId()));
	            question.setAnswerText(row.getAnswText());
	            question.setOptions(new ArrayList<>());
	            question.setSelectedOptions(new ArrayList<>());

	            questionMap.put(row.getQstId(), question);
	            part.getQuestions().add(question);
	        }

	        if (row.getOptId() != null) {
	            SurveyResponseOptionVO option = new SurveyResponseOptionVO();
	            option.setOptId(row.getOptId());
	            option.setOptContent(row.getOptContent());

	            boolean alreadyAdded = question.getOptions()
	                    .stream()
	                    .anyMatch(item -> row.getOptId().equals(item.getOptId()));

	            if (!alreadyAdded) {
	                question.getOptions().add(option);
	            }
	        }

	        if (row.getSelectedOptId() != null) {
	            SurveyResponseOptionVO selectedOption = new SurveyResponseOptionVO();
	            selectedOption.setOptId(row.getSelectedOptId());
	            selectedOption.setOptContent(row.getOptContent());

	            boolean alreadySelected = question.getSelectedOptions()
	                    .stream()
	                    .anyMatch(item -> row.getSelectedOptId().equals(item.getOptId()));

	            if (!alreadySelected) {
	                question.getSelectedOptions().add(selectedOption);
	            }
	        }
	    }

	    List<SurveyResponsePartVO> parts = new ArrayList<>(partMap.values());

	    int totalQuestionCount = parts.stream()
	            .mapToInt(part -> part.getQuestions().size())
	            .sum();

	    int answeredQuestionCount = parts.stream()
	            .flatMap(part -> part.getQuestions().stream())
	            .mapToInt(question -> {
	                boolean hasTextAnswer =
	                        question.getAnswerText() != null
	                                && !question.getAnswerText().isBlank();

	                boolean hasSelectedOption =
	                        question.getSelectedOptions() != null
	                                && !question.getSelectedOptions().isEmpty();

	                return hasTextAnswer || hasSelectedOption ? 1 : 0;
	            })
	            .sum();

	    result.setTotalQuestionCount(totalQuestionCount);
	    result.setAnsweredQuestionCount(answeredQuestionCount);
	    result.setParts(parts);

	    return result;
	}

}
