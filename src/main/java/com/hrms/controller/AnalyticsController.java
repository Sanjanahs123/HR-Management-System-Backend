package com.hrms.controller;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hrms.service.AnalyticsService;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    @GetMapping
    public Map<String, Long> getAnalytics() {

        Map<String, Long> analytics =
                new HashMap<>();

        analytics.put(
                "totalEmployees",
                analyticsService.getTotalEmployees()
        );

        analytics.put(
                "presentToday",
                analyticsService.getPresentToday()
        );

        analytics.put(
                "employeesOnLeave",
                analyticsService.getEmployeesOnLeave()
        );
        
        analytics.put(
                "totalJobs",
                analyticsService.getTotalJobs()
        );

        analytics.put(
                "totalApplications",
                analyticsService.getTotalApplications()
        );

        analytics.put(
                "shortlistedCandidates",
                analyticsService.getShortlistedCandidates()
        );

        analytics.put(
                "selectedCandidates",
                analyticsService.getSelectedCandidates()
        );

        analytics.put(
                "rejectedCandidates",
                analyticsService.getRejectedCandidates()
        );

        analytics.put(
                "totalCandidates",
                analyticsService.getTotalCandidates()
        );

        return analytics;
    }
}
