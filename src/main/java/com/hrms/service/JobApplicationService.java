package com.hrms.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hrms.entity.Job;
import com.hrms.entity.JobApplication;
import com.hrms.repository.JobApplicationRepository;
import com.hrms.repository.JobRepository;

@Service
public class JobApplicationService {

    @Autowired
    private JobApplicationRepository repository;
    
    @Autowired
    private JobRepository jobRepository;

    public JobApplication apply(
            JobApplication application) {

        JobApplication existingApplication =
                repository
                .findByCandidateIdAndJobId(
                        application.getCandidateId(),
                        application.getJobId()
                )
                .orElse(null);

        if(existingApplication != null){

            return null;
        }

        application.setStatus("APPLIED");
        
        Job job =
                jobRepository
                .findById(
                    application.getJobId()
                )
                .orElse(null);

        if(job != null){

            int match =
                    calculateMatchPercentage(
                            job.getRequiredSkills(),
                            application.getSkills()
                    );

            application.setMatchPercentage(
                    match
            );
        }

        return repository.save(application);
    }

    public List<JobApplication> getApplications(
            Long candidateId) {

        return repository.findByCandidateId(
                candidateId
        );
    }
    
    public List<JobApplication> getAllApplications() {

        return repository.findAll();
    }
    
    public boolean hasApplied(
            Long candidateId,
            Long jobId) {

        return repository
                .existsByCandidateIdAndJobId(
                        candidateId,
                        jobId
                );
    }
    
    public JobApplication updateStatus(
            Long id,
            String status) {

        JobApplication application =
                repository
                .findById(id)
                .orElse(null);

        if(application != null){

            application.setStatus(status);

            return repository.save(application);
        }

        return null;
    }
    
    public int calculateMatchPercentage(
            String requiredSkills,
            String candidateSkills) {

        if(requiredSkills == null
                || candidateSkills == null) {

            return 0;
        }

        String[] jobSkills =
                requiredSkills
                .toLowerCase()
                .split(",");

        String[] skills =
                candidateSkills
                .toLowerCase()
                .split(",");

        int matched = 0;

        for(String js : jobSkills){

            for(String cs : skills){

                if(js.trim().equals(cs.trim())){

                    matched++;

                    break;
                }
            }
        }

        return (matched * 100)
                / jobSkills.length;
    }
}
