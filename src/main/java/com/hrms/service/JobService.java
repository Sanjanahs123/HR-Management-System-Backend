package com.hrms.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hrms.entity.Job;
import com.hrms.repository.JobRepository;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public Job addJob(Job job) {

        return jobRepository.save(job);
    }

    public List<Job> getAllJobs() {

        return jobRepository.findAll();
    }

    public Job getJobById(Long id) {

        return jobRepository
                .findById(id)
                .orElse(null);
    }
    
    public Job updateJob(
            Long id,
            Job updatedJob) {

        Job job =
                jobRepository
                .findById(id)
                .orElse(null);

        if(job != null){

            job.setJobTitle(
                    updatedJob.getJobTitle());

            job.setCompanyName(
                    updatedJob.getCompanyName());

            job.setLocation(
                    updatedJob.getLocation());

            job.setSalaryPackage(
                    updatedJob.getSalaryPackage());

            job.setTechStack(
                    updatedJob.getTechStack());

            return jobRepository.save(job);
        }

        return null;
    }
    
    public void deleteJob(Long id) {

        jobRepository.deleteById(id);
    }
}