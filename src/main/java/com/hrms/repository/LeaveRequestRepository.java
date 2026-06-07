package com.hrms.repository;
import java.util.List;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hrms.entity.LeaveRequest;

public interface LeaveRequestRepository
        extends JpaRepository<LeaveRequest, Long> {

    List<LeaveRequest> findByEmployeeId(Long employeeId);
    
    long countByStatus(String status);
    
    List<LeaveRequest> findByStatus(String status);
    
    void deleteByEmployeeId(Long employeeId);

}
