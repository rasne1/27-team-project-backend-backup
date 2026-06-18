package com.ktdsuniversity.edu.domain.course.dao;

import com.ktdsuniversity.edu.domain.course.vo.CourseSkillVO;
import com.ktdsuniversity.edu.domain.course.vo.response.CourseResponseDTO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CourseSkillDao {
    int insertNewCourseSkill(CourseSkillVO courseSkillVO);

    int deleteCourseSkillByCourseId(String courseId);
}
