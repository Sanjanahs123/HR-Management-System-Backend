package com.hrms.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hrms.entity.Employee;
import com.hrms.entity.LeaveRequest;
import com.hrms.repository.EmployeeRepository;
import com.hrms.repository.LeaveRequestRepository;

@Service
public class LeaveRequestService {

    @Autowired
    private LeaveRequestRepository leaveRequestRepository;
    
    @Autowired
    private EmployeeRepository employeeRepository;

    public LeaveRequest applyLeave(
            LeaveRequest leaveRequest) {

        leaveRequest.setStatus("PENDING");

        return leaveRequestRepository.save(leaveRequest);
    }
    
    public List<LeaveRequest> getAllLeaves() {

        return leaveRequestRepository.findAll();
    }
    
    public LeaveRequest approveLeave(Long id) {

        LeaveRequest leave =
                leaveRequestRepository
                .findById(id)
                .orElse(null);

        if (leave != null) {

            Employee employee =
                    employeeRepository
                    .findById(
                            leave.getEmployeeId()
                    )
                    .orElse(null);

            if (employee != null) {

                LocalDate fromDate =
                        LocalDate.parse(
                                leave.getFromDate()
                        );

                LocalDate toDate =
                        LocalDate.parse(
                                leave.getToDate()
                        );

                long leaveDays =
                        ChronoUnit.DAYS
                        .between(
                                fromDate,
                                toDate
                        ) + 1;

                // ADD THIS CHECK HERE
                if (employee.getLeaveBalance() < leaveDays) {

                    throw new RuntimeException(
                            "Insufficient Leave Balance"
                    );
                }

                employee.setLeaveBalance(
                        employee.getLeaveBalance()
                        - (int) leaveDays
                );

                employeeRepository.save(
                        employee
                );
            }

            leave.setStatus("APPROVED");

            if(employee != null){

                employee.setAttendancePercentage(
                    employee.getAttendancePercentage() - 1
                );

                employeeRepository.save(employee);
            }

            return leaveRequestRepository.save(
                    leave
            );
        }

        return null;
    }
    
    public LeaveRequest rejectLeave(Long id) {

        LeaveRequest leave =
                leaveRequestRepository
                .findById(id)
                .orElse(null);

        if(leave != null){

            leave.setStatus("REJECTED");

            return leaveRequestRepository.save(leave);
        }

        return null;
    }
    
    public void deleteLeavesByEmployeeId(Long employeeId) {

        leaveRequestRepository.deleteByEmployeeId(employeeId);
    }
    
    public List<LeaveRequest> getLeavesByEmployeeId(
            Long employeeId) {

        return leaveRequestRepository
                .findByEmployeeId(employeeId);
    }
}