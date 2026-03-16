package com.employee.ems.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.employee.ems.model.Employee;
import com.employee.ems.repository.DepartmentRepository;
import com.employee.ems.service.EmployeeService;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService service;
    @Autowired
private DepartmentRepository departmentRepository;

  @GetMapping("/")
public String viewHomePage(Model model) {

    model.addAttribute("employees", service.getAllEmployees());
    model.addAttribute("employee", new Employee());
    model.addAttribute("departments", departmentRepository.findAll());

    return "index";
}
    @GetMapping("/delete/{id}")
public String deleteEmployee(@PathVariable Long id) {
    service.deleteEmployee(id);
    return "redirect:/";
}
@GetMapping("/edit/{id}")
public String editEmployee(@PathVariable Long id, Model model) {
    Employee employee = service.getEmployeeById(id);
    model.addAttribute("employee", employee);
    return "edit";
}
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute Employee employee) {
        service.saveEmployee(employee);
        return "redirect:/";
    }
}