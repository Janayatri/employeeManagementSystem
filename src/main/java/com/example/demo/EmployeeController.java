
package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/employee/login")
    public String employeeLoginPage() {
        return "employee-login";
    }

    @GetMapping("/employee/register")
    public String employeeRegisterPage() {
        return "employee-register";
    }

    @PostMapping("/employee/register")
    public String registerEmployee(
            Employee employee,
            Model model) {

        String result =
                employeeService.registerEmployee(employee);

        model.addAttribute("message", result);

        if(result.equals("Registration Successful")) {
            return "employee-login";
        }

        return "employee-register";
    }

    @PostMapping("/employee/login")
    public String employeeLogin(
            @RequestParam String email,
            @RequestParam String password,
            Model model) {

        Employee employee =
                employeeService.loginEmployee(email, password);

        if(employee == null) {

            model.addAttribute(
                    "error",
                    "Invalid Email or Password");

            return "employee-login";
        }

        model.addAttribute("employee", employee);

        return "employee-dashboard";
    }
}