package com.hrms.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hrms.entity.LeaveRequest;
import com.hrms.service.LeaveRequestService;

@RestController
@RequestMapping("/api/leaves")
public class LeaveRequestController {

    @Autowired
    private LeaveRequestService leaveRequestService;

    @PostMapping("/apply")
    public LeaveRequest applyLeave(
            @RequestBody LeaveRequest leaveRequest) {

        return leaveRequestService
                .applyLeave(leaveRequest);
    }
    
    @GetMapping
    public List<LeaveRequest> getAllLeaves() {

        return leaveRequestService.getAllLeaves();
    }
    
    @PutMapping("/approve/{id}")
    public LeaveRequest approveLeave(
            @PathVariable Long id) {

        return leaveRequestService
                .approveLeave(id);
    }
    
    @PutMapping("/reject/{id}")
    public LeaveRequest rejectLeave(
            @PathVariable Long id) {

        return leaveRequestService
                .rejectLeave(id);
    }
    
    @GetMapping("/employee/{employeeId}")
    public List<LeaveRequest> getEmployeeLeaves(
            @PathVariable Long employeeId) {

        return leaveRequestService
                .getLeavesByEmployeeId(employeeId);
    }
}
