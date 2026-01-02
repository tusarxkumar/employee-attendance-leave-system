package com.attendance.service;

import com.attendance.exception.EmployeeNotFoundException;
import com.attendance.exception.InvalidLeaveRequestException;
import com.attendance.model.Employee;
import com.attendance.model.Leave;
import com.attendance.repository.EmployeeRepository;
import com.attendance.repository.LeaveRepository;
import org.springframework.stereotype.Service;
import com.attendance.exception.LeaveAlreadyProcessedException;
import com.attendance.exception.AttendanceNotFoundException; // reuse pattern

import java.util.List;

@Service
public class LeaveService {

    private final LeaveRepository leaveRepository;
    private final EmployeeRepository employeeRepository;

    public LeaveService(LeaveRepository leaveRepository,
                        EmployeeRepository employeeRepository) {
        this.leaveRepository = leaveRepository;
        this.employeeRepository = employeeRepository;
    }

    public Leave applyLeave(Long employeeId, Leave leave) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found with id " + employeeId));

        if (leave.getEndDate().isBefore(leave.getStartDate())) {
            throw new InvalidLeaveRequestException(
                    "End date cannot be before start date");
        }

        leave.setEmployee(employee);
        leave.setStatus("PENDING");

        return leaveRepository.save(leave);
    }

    public List<Leave> getLeaveHistory(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found with id " + employeeId));

        return leaveRepository.findByEmployee(employee);
    }
    public Leave approveLeave(Long leaveId) {

        Leave leave = leaveRepository.findById(leaveId)
                .orElseThrow(() ->
                        new AttendanceNotFoundException("Leave not found with id " + leaveId));

        if (!leave.getStatus().equals("PENDING")) {
            throw new LeaveAlreadyProcessedException("Leave already processed");
        }

        leave.setStatus("APPROVED");
        return leaveRepository.save(leave);
    }
    public Leave rejectLeave(Long leaveId) {

        Leave leave = leaveRepository.findById(leaveId)
                .orElseThrow(() ->
                        new AttendanceNotFoundException("Leave not found with id " + leaveId));

        if (!leave.getStatus().equals("PENDING")) {
            throw new LeaveAlreadyProcessedException("Leave already processed");
        }

        leave.setStatus("REJECTED");
        return leaveRepository.save(leave);
    }
    public List<Leave> getPendingLeaves() {
        return leaveRepository.findByStatus("PENDING");
    }

}
