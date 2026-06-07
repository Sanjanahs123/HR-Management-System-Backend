package com.hrms.service;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.time.temporal.ChronoUnit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hrms.entity.Attendance;
import com.hrms.entity.Employee;
import com.hrms.entity.LeaveRequest;
import com.hrms.repository.AttendanceRepository;
import com.hrms.repository.EmployeeRepository;
import com.hrms.repository.LeaveRequestRepository;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;
    
    @Autowired
    private LeaveRequestRepository leaveRequestRepository;

    public Attendance checkIn(Long employeeId) {
    	LocalDate today = LocalDate.now();

    	List<LeaveRequest> approvedLeaves =
    	        leaveRequestRepository.findByStatus(
    	                "APPROVED"
    	        );

    	boolean onLeave = approvedLeaves.stream()
    	        .anyMatch(leave -> {

    	            if(!leave.getEmployeeId()
    	                    .equals(employeeId)) {

    	                return false;
    	            }

    	            LocalDate fromDate =
    	                    LocalDate.parse(
    	                            leave.getFromDate()
    	                    );

    	            LocalDate toDate =
    	                    LocalDate.parse(
    	                            leave.getToDate()
    	                    );

    	            return !today.isBefore(fromDate)
    	                    && !today.isAfter(toDate);
    	        });

    	if(onLeave){

    	    throw new RuntimeException(
    	            "You are on approved leave. Attendance cannot be marked."
    	    );
    	}

        Attendance existingAttendance =
                attendanceRepository
                .findByEmployeeIdAndDate(
                        employeeId,
                        LocalDate.now()
                )
                .orElse(null);

        if(existingAttendance != null) {
            return existingAttendance;
        }

        Attendance attendance = new Attendance();

        attendance.setEmployeeId(employeeId);
        attendance.setDate(LocalDate.now());
        attendance.setCheckIn(LocalTime.now());

        return attendanceRepository.save(attendance);
    }
    
    public Attendance checkOut(Long employeeId) {

        Attendance attendance = attendanceRepository
                .findByEmployeeIdAndDate(
                        employeeId,
                        LocalDate.now()
                )
                .orElse(null);

        if(attendance == null) {
            return null;
        }

        attendance.setCheckOut(LocalTime.now());

        return attendanceRepository.save(attendance);
    }
    
    public List<Attendance> getAttendanceHistory(Long employeeId) {

        return attendanceRepository.findByEmployeeId(employeeId);
    }
    
    public List<Attendance> getTodayAttendance() {

        return attendanceRepository.findByDate(
                LocalDate.now()
        );
    }
    
    
}
