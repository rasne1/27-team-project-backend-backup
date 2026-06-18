package com.ktdsuniversity.edu.domain.course.service;

import com.ktdsuniversity.edu.domain.course.vo.request.CourseRequestDTO;
import com.ktdsuniversity.edu.domain.course.vo.request.CourseSearchDTO;
import com.ktdsuniversity.edu.domain.course.vo.response.CourseResponseDTO;

import java.util.List;

public interface CourseService {
    List<CourseResponseDTO> selectAllCourse(CourseSearchDTO courseSearchDTO);

    CourseResponseDTO selectCourseByCourseId(String courseId);

    boolean createNewCourse(CourseRequestDTO courseRequestDTO);

    boolean updateCourseByCourseId(CourseRequestDTO courseRequestDTO);

    boolean deleteCourseByCourseId(String courseId);
}
