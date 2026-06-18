package com.ktdsuniversity.edu.domain.faq.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.ktdsuniversity.edu.domain.environment.vo.EnvironmentVO;
import com.ktdsuniversity.edu.domain.faq.dao.FaqDao;
import com.ktdsuniversity.edu.domain.faq.vo.request.FaqSearchVO;
import com.ktdsuniversity.edu.domain.faq.vo.request.FaqUpdateVO;
import com.ktdsuniversity.edu.domain.faq.vo.request.FaqWriteVO;
import com.ktdsuniversity.edu.exception.ApiException;




@Service
public class FaqServiceImpl implements FaqService{

	@Autowired
	private FaqDao faqDao;
	
	@Override
	public List<FaqSearchVO> findFaqByCategoryId(FaqSearchVO faqSearchVO) {
		List<FaqSearchVO> faq =this.faqDao.selectFaqByCategory(faqSearchVO);
		
		return faq;
	}

	@Override
	public List<FaqSearchVO> findAdminFaqByCategoryId(FaqSearchVO faqSearchVO) {
		
		List<FaqSearchVO> faq =this.faqDao.selectAdminFaqByCategory(faqSearchVO);
		
		return faq;
	}

	@Override
	public boolean registFaqByFaqId(String faqId) {
		 int updateCount = this.faqDao.updateFaqDisplay(faqId);
		 
		 if (updateCount != 1) {
			throw new ApiException(HttpStatus.INTERNAL_SERVER_ERROR.value(),"FAQ 노출 상태 변경에 실패했습니다.");
			}
		
		return updateCount == 1;
	}

	@Override
	public boolean createAdminFaq( FaqWriteVO faqWriteVO) {
		int count =this.faqDao.insertAdminFaq(faqWriteVO);
		if (count != 1) {
			throw new ApiException(HttpStatus.INTERNAL_SERVER_ERROR.value(),"FAQ 등록에 실패했습니다.");
		}
		return true;
	}

	@Override
	public boolean updateAdminFaq(FaqUpdateVO faqUpdateVO) {
		int count = this.faqDao.updateAdminFaqById(faqUpdateVO);
		if (count != 1) {
			throw new ApiException(HttpStatus.INTERNAL_SERVER_ERROR.value(),"FAQ 수정에 실패했습니다.");
		}
		return true;
	}

	@Override
	public boolean deleteAdminFaq(String faqId) {
		int count = this.faqDao.deleteFaqById(faqId);
		if (count != 1) {
			throw new ApiException(HttpStatus.INTERNAL_SERVER_ERROR.value(),"FAQ 삭제에 실패했습니다.");
		}
		return true;
	}

	@Override
	public List<EnvironmentVO> findCategoryList(String envParentId) {
		List<EnvironmentVO> result =this.faqDao.selectCategory(envParentId);
		return result;
	}

	@Override
	public boolean createCategory(EnvironmentVO environmentVO) {
			
		int duplicateCount = this.faqDao.isCategoryDuplicated(environmentVO.getEnvId());
		
		if(duplicateCount>0) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "이미 존재하는 카테고리ID 입니다.");
		}
			
		int count =this.faqDao.insertCategory(environmentVO);
		
		if (count != 1) {
			throw new ApiException(HttpStatus.INTERNAL_SERVER_ERROR.value(),"카테고리 생성에 실패했습니다.");
		}
		return true;
	}

	@Override
	public boolean deleteCategory(String envId, String envParentId) {
		
		FaqSearchVO faqSearchVO = new FaqSearchVO();
		faqSearchVO.setEnvId(envId);

		int totalCount = this.faqDao.selectFaqAdminCount(faqSearchVO);
		
		if (totalCount > 0) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(),"해당분야에 게시글이 존재합니다.");
		}
		
		
		List<EnvironmentVO> categoryCount =this.faqDao.selectCategory(envParentId);
		
		if(categoryCount.size() <= 1) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "분야는 최소 1개 이상 존재해야 합니다.");
		}
		
		int deleteCount = this.faqDao.deleteCategory(envId);	
		if (deleteCount != 1) {
			throw new ApiException(HttpStatus.INTERNAL_SERVER_ERROR.value(), "분야 삭제에 실패했습니다.");
		}
		
		return true;
	}

	@Override
	public List<FaqSearchVO> findAllList(FaqSearchVO faqSearchVO) {
		List<FaqSearchVO> result =this.faqDao.findAllList(faqSearchVO);
		return result;
	}

	@Override
	public int selectFaqCount(FaqSearchVO faqSearchVO) {
		return this.faqDao.selectFaqCount(faqSearchVO);
	}

	@Override
	public int selectFaqAdminCount(FaqSearchVO faqSearchVO) {
		return this.faqDao.selectFaqAdminCount(faqSearchVO);
	}

	@Override
	public List<FaqSearchVO> findAdminFaqAllList(String envId) {
		
		return this.faqDao.findAdminAllList(envId);
	}

	@Override
	public boolean alldeleteAdminFaq(String envId) {
		
		int deleteCount = this.faqDao.deleteAllFaqByCategory(envId);	
		if (deleteCount == 0) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(), "해당분야에 질문이 없습니다.");
		}
		return true;
	}

//	

	


}
