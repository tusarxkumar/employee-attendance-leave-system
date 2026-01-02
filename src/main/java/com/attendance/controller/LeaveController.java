package com.attendance.controller;

import com.attendance.model.Leave;
import com.attendance.service.LeaveService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @PostMapping("/apply/{employeeId}")
    public Leave applyLeave(
            @PathVariable Long employeeId,
            @RequestBody Leave leave) {

        return leaveService.applyLeave(employeeId, leave);
    }

    @GetMapping("/employee/{employeeId}")
    public List<Leave> getLeaveHistory(@PathVariable Long employeeId) {
        return leaveService.getLeaveHistory(employeeId);
    }
    @GetMapping("/pending")
    public List<Leave> getPendingLeaves() {
        return leaveService.getPendingLeaves();
    }

    @PostMapping("/approve/{leaveId}")
    public Leave approveLeave(@PathVariable Long leaveId) {
        return leaveService.approveLeave(leaveId);
    }

    @PostMapping("/reject/{leaveId}")
    public Leave rejectLeave(@PathVariable Long leaveId) {
        return leaveService.rejectLeave(leaveId);
    }

}
