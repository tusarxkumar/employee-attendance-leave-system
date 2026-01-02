package com.attendance.service;

import com.attendance.exception.AttendanceAlreadyMarkedException;
import com.attendance.exception.AttendanceNotFoundException;
import com.attendance.exception.EmployeeNotFoundException;
import com.attendance.model.Attendance;
import com.attendance.model.Employee;
import com.attendance.repository.AttendanceRepository;
import com.attendance.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    public AttendanceService(AttendanceRepository attendanceRepository,
                             EmployeeRepository employeeRepository) {
        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
    }

    // CHECK-IN
    public Attendance checkIn(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found with id " + employeeId));

        LocalDate today = LocalDate.now();

        attendanceRepository.findByEmployeeAndDate(employee, today)
                .ifPresent(a -> {
                    throw new AttendanceAlreadyMarkedException(
                            "Attendance already marked for today");
                });

        Attendance attendance = new Attendance();
        attendance.setEmployee(employee);
        attendance.setDate(today);
        attendance.setCheckInTime(LocalTime.now());

        return attendanceRepository.save(attendance);
    }

    // CHECK-OUT
    public Attendance checkOut(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found with id " + employeeId));

        Attendance attendance = attendanceRepository
                .findByEmployeeAndDate(employee, LocalDate.now())
                .orElseThrow(() ->
                        new AttendanceNotFoundException("No check-in found for today"));

        attendance.setCheckOutTime(LocalTime.now());
        return attendanceRepository.save(attendance);
    }


    public List<Attendance> getAttendanceHistory(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found with id " + employeeId));

        return attendanceRepository.findByEmployeeOrderByDateDesc(employee);
    }

    public List<Attendance> getAttendanceHistoryBetweenDates(
            Long employeeId,
            LocalDate startDate,
            LocalDate endDate) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found with id " + employeeId));

        return attendanceRepository.findByEmployeeAndDateBetween(
                employee, startDate, endDate);
    }

}
