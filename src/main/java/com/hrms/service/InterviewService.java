package com.hrms.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hrms.entity.Interview;
import com.hrms.repository.InterviewRepository;

@Service
public class InterviewService {

    @Autowired
    private InterviewRepository interviewRepository;

    public Interview scheduleInterview(
            Interview interview) {

        return interviewRepository.save(
                interview
        );
    }

    public List<Interview>
    getCandidateInterviews(
            Long candidateId) {

        return interviewRepository
                .findByCandidateId(
                        candidateId
                );
    }

    public List<Interview> getAll() {

        return interviewRepository.findAll();
    }
}
