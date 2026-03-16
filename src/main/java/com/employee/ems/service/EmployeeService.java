package com.employee.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.ems.model.Employee;
import com.employee.ems.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public void saveEmployee(Employee employee) {
        repository.save(employee);
    }
    public void deleteEmployee(Long id) {
    repository.deleteById(id);
}
public Employee getEmployeeById(Long id) {
    return repository.findById(id).orElse(null);
}
}