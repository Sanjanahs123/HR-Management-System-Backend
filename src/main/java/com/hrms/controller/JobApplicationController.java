package com.hrms.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hrms.entity.JobApplication;
import com.hrms.service.JobApplicationService;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {

    @Autowired
    private JobApplicationService service;

    @PostMapping
    public String apply(
            @RequestBody JobApplication application) {

        JobApplication savedApplication =
                service.apply(application);

        if(savedApplication == null){

            return "Already Applied";
        }

        return "Application Submitted";
    }

    @GetMapping("/{candidateId}")
    public List<JobApplication> getApplications(
            @PathVariable Long candidateId) {

        return service.getApplications(
                candidateId
        );
    }
    
    @GetMapping
    public List<JobApplication> getAllApplications() {

        return service.getAllApplications();
    }
    
    @GetMapping("/check/{candidateId}/{jobId}")
    public boolean hasApplied(
            @PathVariable Long candidateId,
            @PathVariable Long jobId) {

        return service.hasApplied(
                candidateId,
                jobId
        );
    }
    
    @PutMapping("/{id}/{status}")
    public JobApplication updateStatus(
            @PathVariable Long id,
            @PathVariable String status) {

        return service.updateStatus(
                id,
                status
        );
    }
}
