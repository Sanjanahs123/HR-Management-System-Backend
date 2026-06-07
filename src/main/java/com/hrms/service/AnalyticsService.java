package com.hrms.service;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hrms.entity.LeaveRequest;
import com.hrms.entity.Role;
import com.hrms.repository.AttendanceRepository;
import com.hrms.repository.EmployeeRepository;
import com.hrms.repository.JobApplicationRepository;
import com.hrms.repository.JobRepository;
import com.hrms.repository.LeaveRequestRepository;
import com.hrms.repository.UserRepository;

@Service
public class AnalyticsService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private LeaveRequestRepository leaveRequestRepository;
    
    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private JobApplicationRepository jobApplicationRepository;
    
    @Autowired
    private UserRepository userRepository;

    public long getTotalEmployees() {

        return employeeRepository.count();
    }

    public long getPresentToday() {

        return attendanceRepository.countByDate(
                LocalDate.now()
        );
    }

    public long getEmployeesOnLeave() {

        LocalDate today = LocalDate.now();

        List<LeaveRequest> approvedLeaves =
                leaveRequestRepository.findByStatus("APPROVED");

        return approvedLeaves.stream()
                .filter(leave -> {

                    LocalDate fromDate =
                            LocalDate.parse(leave.getFromDate());

                    LocalDate toDate =
                            LocalDate.parse(leave.getToDate());

                    return !today.isBefore(fromDate)
                            && !today.isAfter(toDate);

                })
                .count();
    }
    
    public long getTotalJobs() {

        return jobRepository.count();
    }

    public long getTotalApplications() {

        return jobApplicationRepository.count();
    }

    public long getShortlistedCandidates() {

        return jobApplicationRepository
                .countByStatus("SHORTLISTED");
    }

    public long getSelectedCandidates() {

        return jobApplicationRepository
                .countByStatus("SELECTED");
    }

    public long getRejectedCandidates() {

        return jobApplicationRepository
                .countByStatus("REJECTED");
    }

    public long getTotalCandidates() {

        return userRepository
                .countByRole(Role.CANDIDATE);
    }
}
