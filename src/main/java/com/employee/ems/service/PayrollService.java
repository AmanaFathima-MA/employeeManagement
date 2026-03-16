package com.employee.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.ems.model.Payroll;
import com.employee.ems.repository.PayrollRepository;

@Service
public class PayrollService {

    @Autowired
    private PayrollRepository repository;

    public List<Payroll> getAllPayrolls() {
        return repository.findAll();
    }

    public void savePayroll(Payroll payroll) {

        double total = payroll.getBasicSalary()
                + payroll.getBonus()
                - payroll.getDeduction();

        payroll.setTotalSalary(total);

        repository.save(payroll);
    }
}