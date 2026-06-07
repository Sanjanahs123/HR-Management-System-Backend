package com.hrms.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hrms.entity.Interview;

public interface InterviewRepository
        extends JpaRepository<Interview, Long> {

    List<Interview> findByCandidateId(
            Long candidateId
    );
}
