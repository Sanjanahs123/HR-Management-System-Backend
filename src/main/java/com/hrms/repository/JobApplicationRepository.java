package com.hrms.repository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.hrms.entity.JobApplication;

public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByCandidateId(
            Long candidateId
    );
    
    long count();
    long countByStatus(String status);
    
    Optional<JobApplication>
    findByCandidateIdAndJobId(
            Long candidateId,
            Long jobId
    );
    
    boolean existsByCandidateIdAndJobId(
            Long candidateId,
            Long jobId
    );
}
