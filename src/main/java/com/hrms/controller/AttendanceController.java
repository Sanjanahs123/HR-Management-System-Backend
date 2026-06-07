package com.hrms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hrms.entity.Attendance;
import com.hrms.service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping("/checkin/{employeeId}")
    public Attendance checkIn(
            @PathVariable Long employeeId) {

        return attendanceService.checkIn(employeeId);
    }
    
    @PostMapping("/checkout/{employeeId}")
    public Attendance checkOut(
            @PathVariable Long employeeId) {

        return attendanceService.checkOut(employeeId);
    }
    
    @GetMapping("/history/{employeeId}")
    public List<Attendance> getAttendanceHistory(
            @PathVariable Long employeeId) {

        return attendanceService.getAttendanceHistory(employeeId);
    }
    
    @GetMapping("/today")
    public List<Attendance> getTodayAttendance() {

        return attendanceService.getTodayAttendance();
    }
}
