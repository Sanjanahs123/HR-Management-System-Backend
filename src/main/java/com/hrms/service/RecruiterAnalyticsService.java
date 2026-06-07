package com.hrms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hrms.repository.JobApplicationRepository;
import com.hrms.repository.JobRepository;

@Service
public class RecruiterAnalyticsService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private JobApplicationRepository applicationRepository;

    public long totalJobs() {

        return jobRepository.count();
    }

    public long totalApplications() {

        return applicationRepository.count();
    }

    public long shortlistedCandidates() {

        return applicationRepository
                .countByStatus("SHORTLISTED");
    }

    public long selectedCandidates() {

        return applicationRepository
                .countByStatus("SELECTED");
    }

    public long rejectedCandidates() {

        return applicationRepository
                .countByStatus("REJECTED");
    }
}