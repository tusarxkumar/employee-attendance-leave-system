package com.attendance.controller;

import com.attendance.model.Attendance;
import com.attendance.service.AttendanceService;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping("/check-in/{employeeId}")
    public Attendance checkIn(@PathVariable Long employeeId) {
        return attendanceService.checkIn(employeeId);
    }

    @PostMapping("/check-out/{employeeId}")
    public Attendance checkOut(@PathVariable Long employeeId) {
        return attendanceService.checkOut(employeeId);
    }


    @GetMapping("/employee/{employeeId}")
    public List<Attendance> getAttendanceHistory(@PathVariable Long employeeId) {
        return attendanceService.getAttendanceHistory(employeeId);
    }

    @GetMapping("/employee/{employeeId}/range")
    public List<Attendance> getAttendanceByDateRange(
            @PathVariable Long employeeId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {

        return attendanceService.getAttendanceHistoryBetweenDates(
                employeeId, startDate, endDate);
    }

}
