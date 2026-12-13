
package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private AdminRepo adminRepo;

    @Autowired
    private EmployeeRepo employeeRepo;

    // Admin Login
    public Admin loginAdmin(String email, String password) {

        Admin admin = adminRepo.findByEmail(email);

        if (admin != null &&
                admin.getPassword().equals(password)) {

            return admin;
        }

        return null;
    }

    // View All Employees
    public List<Employee> getAllEmployees() {

        return employeeRepo.findAll();
    }

    // Get Employee By Id
    public Employee getEmployeeById(Long id) {

        return employeeRepo.findById(id).orElse(null);
    }

    // Update Employee
    public String updateEmployee(Long id, Employee updatedEmployee) {

        Employee employee =
                employeeRepo.findById(id).orElse(null);

        if (employee == null) {
            return "Employee Not Found";
        }

        employee.setName(updatedEmployee.getName());
        employee.setEmail(updatedEmployee.getEmail());
        employee.setRole(updatedEmployee.getRole());
        employee.setPhoneNumber(updatedEmployee.getPhoneNumber());

        employeeRepo.save(employee);

        return "Employee Updated Successfully";
    }

    // Delete Employee
    public String deleteEmployee(Long id) {

        Employee employee =
                employeeRepo.findById(id).orElse(null);

        if (employee == null) {
            return "Employee Not Found";
        }

        employeeRepo.deleteById(id);

        return "Employee Deleted Successfully";
    }
}