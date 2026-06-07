package com.hrms.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.hrms.entity.Job;

public interface JobRepository
        extends JpaRepository<Job, Long> {

}
