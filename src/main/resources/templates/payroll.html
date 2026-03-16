package com.employee.ems.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.employee.ems.model.Payroll;
import com.employee.ems.service.PayrollService;
import com.employee.ems.service.EmployeeService;

@Controller
@RequestMapping("/payroll")
public class PayrollController {

    @Autowired
    private PayrollService payrollService;

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public String viewPayrollPage(Model model) {

        model.addAttribute("payrolls", payrollService.getAllPayrolls());
        model.addAttribute("employees", employeeService.getAllEmployees());
        model.addAttribute("payroll", new Payroll());

        return "payroll";
    }

    @PostMapping("/save")
    public String savePayroll(@ModelAttribute Payroll payroll) {

        payrollService.savePayroll(payroll);

        return "redirect:/payroll";
    }
}