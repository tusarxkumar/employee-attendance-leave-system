package com.attendance.repository;

import com.attendance.model.Attendance;
import com.attendance.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.LocalDate;
import java.time.LocalDate;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    Optional<Attendance> findByEmployeeAndDate(Employee employee, LocalDate date);
    List<Attendance> findByEmployeeOrderByDateDesc(Employee employee);

    List<Attendance> findByEmployeeAndDateBetween(
            Employee employee,
            LocalDate startDate,
            LocalDate endDate
    );
}
