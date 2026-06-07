package com.hrms.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hrms.service.RecruiterAnalyticsService;

@RestController
@RequestMapping("/api/recruiter/analytics")
public class RecruiterAnalyticsController {

    @Autowired
    private RecruiterAnalyticsService service;

    @GetMapping
    public Map<String, Long> analytics() {

        Map<String, Long> data =
                new HashMap<>();

        data.put(
                "totalJobs",
                service.totalJobs()
        );

        data.put(
                "totalApplications",
                service.totalApplications()
        );

        data.put(
                "shortlistedCandidates",
                service.shortlistedCandidates()
        );

        data.put(
                "selectedCandidates",
                service.selectedCandidates()
        );

        data.put(
                "rejectedCandidates",
                service.rejectedCandidates()
        );

        return data;
    }
}