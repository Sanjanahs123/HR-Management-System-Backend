package com.hrms.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hrms.entity.Interview;
import com.hrms.service.InterviewService;

@RestController
@RequestMapping("/api/interviews")
public class InterviewController {

    @Autowired
    private InterviewService interviewService;

    @PostMapping
    public Interview scheduleInterview(
            @RequestBody Interview interview) {

        return interviewService
                .scheduleInterview(
                        interview
                );
    }

    @GetMapping
    public List<Interview> getAll() {

        return interviewService.getAll();
    }

    @GetMapping("/{candidateId}")
    public List<Interview>
    getCandidateInterviews(
            @PathVariable Long candidateId) {

        return interviewService
                .getCandidateInterviews(
                        candidateId
                );
    }
}
