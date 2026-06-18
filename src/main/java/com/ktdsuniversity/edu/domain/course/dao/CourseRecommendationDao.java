package com.ktdsuniversity.edu.domain.course.dao;

import com.ktdsuniversity.edu.domain.course.vo.CourseRecommendationVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CourseRecommendationDao {
    CourseRecommendationVO selectCourseRecommendByUsrId(String usrId);
}
