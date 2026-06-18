package com.ktdsuniversity.edu.domain.skill.web;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.skill.service.SkillService;
import com.ktdsuniversity.edu.domain.skill.vo.SkillVO;
import com.ktdsuniversity.edu.exception.ApiException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/skill")
public class SkillApiController {

    @Autowired
    private SkillService skillService;

    @GetMapping("/list/{keyword}")
    public ResponseEntity<ResponseDTO> getSkillList(@PathVariable String keyword) {
        List<SkillVO> skillList = this.skillService.selectSkillByKeyword(keyword);
        if (skillList.isEmpty()) {
            throw new ApiException(HttpStatus.NO_CONTENT.value(), "조회된 결과가 없습니다.");
        }
        return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), skillList));
    }

}
