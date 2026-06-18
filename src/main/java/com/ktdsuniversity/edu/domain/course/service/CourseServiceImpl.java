package com.ktdsuniversity.edu.domain.course.service;

import com.ktdsuniversity.edu.domain.course.dao.CourseDao;
import com.ktdsuniversity.edu.domain.course.dao.CourseRecommendationDao;
import com.ktdsuniversity.edu.domain.course.dao.CourseSkillDao;
import com.ktdsuniversity.edu.domain.course.vo.CourseSkillVO;
import com.ktdsuniversity.edu.domain.course.vo.request.CourseRequestDTO;
import com.ktdsuniversity.edu.domain.course.vo.request.CourseSearchDTO;
import com.ktdsuniversity.edu.domain.course.vo.response.CourseResponseDTO;
import com.ktdsuniversity.edu.domain.skill.dao.SkillDao;
import com.ktdsuniversity.edu.domain.skill.service.SkillService;
import com.ktdsuniversity.edu.domain.skill.vo.SkillVO;
import com.ktdsuniversity.edu.exception.ApiException;
import com.ktdsuniversity.edu.utils.AuthUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseDao courseDao;

    @Autowired
    private CourseSkillDao courseSkillDao;

    @Autowired
    private SkillDao skillDao;

    @Autowired
    private CourseRecommendationDao courseRecommendationDao;

    @Autowired
    private SkillService skillService;

    @Override
    public List<CourseResponseDTO> selectAllCourse(CourseSearchDTO courseSearchDTO) {
        int courseCount = this.courseDao.selectCourseCount(courseSearchDTO);
        courseSearchDTO.computePagination(courseCount);
        if (courseCount == 0) {
            return null;
        }

        return this.courseDao.selectAllCourse(courseSearchDTO);
    }

    @Override
    public CourseResponseDTO selectCourseByCourseId(String courseId) {
        return this.courseDao.selectCourseByCourseId(courseId);
    }

    @Transactional
    @Override
    public boolean createNewCourse(CourseRequestDTO courseRequestDTO) {
        int insertCourseCount = this.courseDao.insertNewCourse(courseRequestDTO);
        if (insertCourseCount == 0) {
            throw new ApiException(HttpStatus.BAD_REQUEST.value(), "강의 등록에 실패했습니다.");
        }

        CourseSkillVO courseSkillVO = new CourseSkillVO();
        courseSkillVO.setCourseId(courseRequestDTO.getCourseId());

        int insertCourseSkillCount = 0;
        for (SkillVO skillVO : courseRequestDTO.getSkillVOList()) {
            String skillId = this.skillService.getSkillId(skillVO);
            courseSkillVO.setSkillId(skillId);

            insertCourseSkillCount += this.courseSkillDao.insertNewCourseSkill(courseSkillVO);
        }
        if (courseRequestDTO.getSkillVOList().size() != insertCourseSkillCount) {
            throw new ApiException(HttpStatus.BAD_REQUEST.value(), "강의 등록에 실패했습니다.");
        }
        return insertCourseCount > 0;
    }

    @Transactional
    @Override
    public boolean updateCourseByCourseId(CourseRequestDTO courseRequestDTO) {
        int updateCourseCount = this.courseDao.updateCourseByCourseId(courseRequestDTO);
        if (updateCourseCount == 0) {
            throw new ApiException(HttpStatus.BAD_REQUEST.value(), "강의 수정에 실패했습니다.");
        }

        int skillDeleteCount = this.courseSkillDao.deleteCourseSkillByCourseId(courseRequestDTO.getCourseId());
        if (skillDeleteCount == 0) {
            throw new ApiException(HttpStatus.BAD_REQUEST.value(), "강의 수정에 실패했습니다.");
        }

        if (courseRequestDTO.getSkillVOList() != null && !courseRequestDTO.getSkillVOList().isEmpty()) {
            CourseSkillVO courseSkillVO = new CourseSkillVO();
            courseSkillVO.setCourseId(courseRequestDTO.getCourseId());

            int insertCourseSkillCount = 0;
            for (SkillVO skillVO : courseRequestDTO.getSkillVOList()) {
                String skillId = this.skillService.getSkillId(skillVO);
                courseSkillVO.setSkillId(skillId);

                insertCourseSkillCount += this.courseSkillDao.insertNewCourseSkill(courseSkillVO);
            }
            if (courseRequestDTO.getSkillVOList().size() != insertCourseSkillCount) {
                throw new ApiException(HttpStatus.BAD_REQUEST.value(), "강의 수정에 실패했습니다.");
            }
        }

        return updateCourseCount > 0;
    }

    @Transactional
    @Override
    public boolean deleteCourseByCourseId(String courseId) {
        int courseDeleteCount = this.courseDao.deleteCourseByCourseId(courseId);
        int courseSkillDeleteCount = this.courseSkillDao.deleteCourseSkillByCourseId(courseId);

        return courseDeleteCount > 0 && courseSkillDeleteCount > 0;
    }
}
