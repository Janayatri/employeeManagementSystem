package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    // Register Employee
    public String registerEmployee(Employee employee) {

        Employee existingEmployee =
                employeeRepo.findByEmail(employee.getEmail());

        if (existingEmployee != null) {
            return "Email already exists";
        }

        String phone = employee.getPhoneNumber();

        if (phone == null || !phone.matches("\\d{10}")) {
            return "Phone number must contain exactly 10 digits";
        }

        String password = employee.getPassword();

        String regex =
                "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$";

        if (!password.matches(regex)) {
            return "Password must contain uppercase, lowercase, digit and special character";
        }

        employeeRepo.save(employee);

        return "Registration Successful";
    }

    // Employee Login
    public Employee loginEmployee(String email, String password) {

        Employee employee =
                employeeRepo.findByEmail(email);

        if (employee != null &&
                employee.getPassword().equals(password)) {

            return employee;
        }

        return null;
    }

    // View Employee By Id
    public Employee getEmployeeById(Long id) {

        return employeeRepo.findById(id).orElse(null);
    }

    // View All Employees
    public List<Employee> getAllEmployees() {

        return employeeRepo.findAll();
    }
}