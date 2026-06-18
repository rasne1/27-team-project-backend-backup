package com.ktdsuniversity.edu.domain.faq.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.environment.vo.EnvironmentVO;
import com.ktdsuniversity.edu.domain.faq.vo.FaqVO;
import com.ktdsuniversity.edu.domain.faq.vo.request.FaqSearchVO;
import com.ktdsuniversity.edu.domain.faq.vo.request.FaqUpdateVO;
import com.ktdsuniversity.edu.domain.faq.vo.request.FaqWriteVO;
//import com.ktdsuniversity.edu.questions.vo.QuestionsVO;


@Mapper
public interface FaqDao {

	List<FaqSearchVO> selectFaqByCategory(FaqSearchVO faqSearchVO);

	List<FaqSearchVO> selectAdminFaqByCategory(FaqSearchVO faqSearchVO);

	int updateFaqDisplay(String faqId);

	int insertAdminFaq( FaqWriteVO faqWriteVO);

	int updateAdminFaqById(FaqUpdateVO faqUpdateVO);

	int deleteFaqById(String faqId);

	List<EnvironmentVO> selectCategory(String envParentId);

	int insertCategory(EnvironmentVO environmentVO);

	int isCategoryDuplicated(String envId);

	int deleteCategory(String envId);

	List<FaqSearchVO> findAllList(FaqSearchVO faqSearchVO);

	int selectFaqCount(FaqSearchVO faqSearchVO);

	int selectFaqAdminCount(FaqSearchVO faqSearchVO);

	List<FaqSearchVO> findAdminAllList(String envId);

	int deleteAllFaqByCategory(String envId);


	

}
