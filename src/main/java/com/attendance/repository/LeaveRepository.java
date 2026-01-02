package com.attendance.repository;

import com.attendance.model.Leave;
import com.attendance.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRepository extends JpaRepository<Leave, Long> {

    List<Leave> findByEmployee(Employee employee);
    List<Leave> findByStatus(String status);
}
