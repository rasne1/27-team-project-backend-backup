package com.ktdsuniversity.edu.domain.course.dao;

import com.ktdsuniversity.edu.domain.course.vo.request.CourseRequestDTO;
import com.ktdsuniversity.edu.domain.course.vo.request.CourseSearchDTO;
import com.ktdsuniversity.edu.domain.course.vo.response.CourseResponseDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CourseDao {
    int insertNewCourse(CourseRequestDTO courseRequestDTO);

    CourseResponseDTO selectCourseByCourseId(String courseId);

    List<CourseResponseDTO> selectAllCourse(CourseSearchDTO courseSearchDTO);

    List<CourseResponseDTO> selectAllCourseForAi();

    int selectCourseCount(CourseSearchDTO courseSearchDTO);

    int updateCourseByCourseId(CourseRequestDTO courseRequestDTO);

    int deleteCourseByCourseId(String courseId);
}
