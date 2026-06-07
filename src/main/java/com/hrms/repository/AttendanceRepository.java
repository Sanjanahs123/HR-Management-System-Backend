package com.hrms.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hrms.entity.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    Optional<Attendance> findByEmployeeIdAndDate(
            Long employeeId,
            LocalDate date
    );
    
    List<Attendance> findByEmployeeId(Long employeeId);
    
    long countByDate(LocalDate date);
    
    List<Attendance> findByDate(LocalDate date);
    
    

}
