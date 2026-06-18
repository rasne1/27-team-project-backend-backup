package com.ktdsuniversity.edu.domain.survey.detail.web;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.survey.detail.service.SurveyDetailService;
import com.ktdsuniversity.edu.domain.survey.detail.vo.SurveyDetailVO;

@Controller
public class SurveyDetailApiController {

    @Autowired
    private SurveyDetailService surveyDetailService;

    @PreAuthorize("hasAnyRole('020100', '020200')")
    @GetMapping("/api/surveys/{svId}/detail")
    @ResponseBody
    public  ResponseEntity<ResponseDTO> viewSurveyDetail(@PathVariable String svId) {
        List<SurveyDetailVO> detail = this.surveyDetailService.findSurveyDetail(svId);
        Map<String, Object> jsonResult = new HashMap<>();
        jsonResult.put("result", detail);
        return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), jsonResult));
    }
    
    @PreAuthorize("hasAnyRole('020100', '020200')")
    @GetMapping("/api/surveys/{svId}/edit-detail")
    @ResponseBody
    public ResponseEntity<ResponseDTO> viewSurveyDetailUpdate(
            @PathVariable String svId) {

        List<SurveyDetailVO> detail =
                this.surveyDetailService.getSurveyDetailUpdate(svId);

        Map<String, Object> jsonResult = new HashMap<>();

        jsonResult.put("result", detail);

        return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), jsonResult));
    }
    

}