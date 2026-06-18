package com.ktdsuniversity.edu.domain.survey.preview.web;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ktdsuniversity.edu.domain.survey.preview.service.SurveyPreviewService;

@RestController
public class SurveyPreviewApiController {

    @Autowired
    private SurveyPreviewService surveyPreviewService;

    @PreAuthorize("hasAnyRole('020100', '020200')")
    @GetMapping("/api/survey-preview/{svId}/stat")
    public Map<String, Object> viewSurveyPreviewStat(@PathVariable String svId) {

        Map<String, Object> jsonResult = new HashMap<>();

        jsonResult.put("result", this.surveyPreviewService.findSurveyPreviewStat(svId));

        return jsonResult;
    }

    @PreAuthorize("hasAnyRole('020100', '020200')")
    @GetMapping("/api/survey-preview/{svId}/text-answer")
    public Map<String, Object> viewSurveyPreviewTextAnswer(@PathVariable String svId) {

        Map<String, Object> jsonResult = new HashMap<>();

        jsonResult.put("result", this.surveyPreviewService.findSurveyPreviewTextAnswer(svId));

        return jsonResult;
    }

    @PreAuthorize("hasAnyRole('020100', '020200')")
    @GetMapping("/api/survey-preview/{svId}/participation")
    public Map<String, Object> viewSurveyParticipation(@PathVariable String svId) {

        Map<String, Object> jsonResult = new HashMap<>();

        jsonResult.put("result", this.surveyPreviewService.findSurveyParticipation(svId));

        return jsonResult;
    }
    
    @PreAuthorize("hasAnyRole('020100', '020200')")
    @GetMapping("/api/survey-preview/{svId}/compare-stat")
    public Map<String, Object> viewSurveyCompareStat(@PathVariable String svId) {
        Map<String, Object> jsonResult = new HashMap<>();
        
        jsonResult.put("result", this.surveyPreviewService.findSurveyCompareStat(svId));
        
        return jsonResult;
    }
    
    @PreAuthorize("hasAnyRole('020100', '020200')")
    @GetMapping("/api/survey-preview/{svId}/compare-text-answer")
    public Map<String, Object> viewSurveyCompareTextAnswer(@PathVariable String svId) {
        Map<String, Object> jsonResult = new HashMap<>();
        jsonResult.put("result", this.surveyPreviewService.findSurveyCompareTextAnswer(svId));
        return jsonResult;
    }
}