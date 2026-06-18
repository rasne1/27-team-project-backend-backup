package com.ktdsuniversity.edu.domain.faq.service;

import java.util.List;

import com.ktdsuniversity.edu.domain.environment.vo.EnvironmentVO;
import com.ktdsuniversity.edu.domain.faq.vo.request.FaqSearchVO;
import com.ktdsuniversity.edu.domain.faq.vo.request.FaqUpdateVO;
import com.ktdsuniversity.edu.domain.faq.vo.request.FaqWriteVO;
//import com.ktdsuniversity.edu.questions.vo.QuestionsVO;


public interface FaqService {

	List<FaqSearchVO> findFaqByCategoryId(FaqSearchVO faqSearchVO);

	List<FaqSearchVO> findAdminFaqByCategoryId(FaqSearchVO faqSearchVO);

	boolean registFaqByFaqId(String faqId);

	boolean createAdminFaq( FaqWriteVO faqWriteVO);

	boolean updateAdminFaq(FaqUpdateVO faqUpdateVO);

	boolean deleteAdminFaq(String faqId);

	List<EnvironmentVO> findCategoryList(String envParentId);

	boolean createCategory(EnvironmentVO environmentVO);

	boolean deleteCategory(String envId, String envParentId);

	List<FaqSearchVO> findAllList(FaqSearchVO faqSearchVO);

	int selectFaqCount(FaqSearchVO faqSearchVO);

	int selectFaqAdminCount(FaqSearchVO faqSearchVO);

	List<FaqSearchVO> findAdminFaqAllList(String envId);

	boolean alldeleteAdminFaq(String envId);

	//

	



}
