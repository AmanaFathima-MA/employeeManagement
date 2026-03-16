package com.employee.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.employee.ems.model.Payroll;

public interface PayrollRepository extends JpaRepository<Payroll, Long> {

}