package com.ktdsuniversity.edu.domain.course.web;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.course.service.CourseService;
import com.ktdsuniversity.edu.domain.course.vo.request.CourseRequestDTO;
import com.ktdsuniversity.edu.domain.course.vo.request.CourseSearchDTO;
import com.ktdsuniversity.edu.domain.course.vo.response.CourseResponseDTO;
import com.ktdsuniversity.edu.exception.ApiException;
import com.ktdsuniversity.edu.utils.AuthUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/course")
public class CourseApiController {

    @Autowired
    private CourseService courseService;

    @PostMapping("/list")
    public ResponseEntity<ResponseDTO> getCourseList(@RequestBody CourseSearchDTO courseSearchDTO) {
        List<CourseResponseDTO> courseList = this.courseService.selectAllCourse(courseSearchDTO);
        if (courseList.isEmpty()) {
            throw new ApiException(HttpStatus.NO_CONTENT.value(), "등록된 강의가 없습니다.");
        }
        return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("result", courseList, "pagination", courseSearchDTO)));
    }

    @GetMapping("/{courseId}")
    public ResponseEntity<ResponseDTO> getCourse(@PathVariable String courseId) {
        CourseResponseDTO course = this.courseService.selectCourseByCourseId(courseId);
        if (course == null) {
            throw new ApiException(HttpStatus.NO_CONTENT.value(), "강의를 찾을 수 없습니다.");
        }
        return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), course));
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> createCourse(@RequestBody CourseRequestDTO courseRequestDTO) {
        courseRequestDTO.setCreateId(AuthUtil.getPkId());
        boolean isSuccess = this.courseService.createNewCourse(courseRequestDTO);
        if (isSuccess) {
            return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("message", "강의 정보 등록을 성공했습니다.")));
        }
        throw new ApiException(HttpStatus.BAD_REQUEST.value(), "강의 정보 등록을 실패했습니다.");
    }

    @PostMapping("/update")
    public ResponseEntity<ResponseDTO> updateCourse(@RequestBody CourseRequestDTO courseRequestDTO) {
        courseRequestDTO.setCreateId(AuthUtil.getPkId());
        boolean isSuccess = this.courseService.updateCourseByCourseId(courseRequestDTO);
        if (isSuccess) {
            return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("message", "강의 정보 수정을 성공했습니다.")));
        }
        throw new ApiException(HttpStatus.BAD_REQUEST.value(), "강의 정보 수정을 실패했습니다.");
    }
    
    @DeleteMapping("/delete/{courseId}")
    public ResponseEntity<ResponseDTO> deleteCourse(@PathVariable String courseId) {
        boolean isSuccess = this.courseService.deleteCourseByCourseId(courseId);
        if (isSuccess) {
            return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("message", "강의 정보 삭제를 성공했습니다.")));
        }
        throw new ApiException(HttpStatus.BAD_REQUEST.value(), "강의 정보 삭제를 실패했습니다.");
    }
}
