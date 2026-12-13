
package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
//
//@Controller
//public class AdminController {
//
//    @Autowired
//    private AdminService adminService;
//
//    @GetMapping("/admin/login")
//    public String adminLoginPage() {
//        return "admin-login";
//    }
//
//    @PostMapping("/admin/login")
//    public String adminLogin(
//            @RequestParam String email,
//            @RequestParam String password,
//            Model model) {
//
//        Admin admin =
//                adminService.loginAdmin(email, password);
//
//        if(admin == null) {
//
//            model.addAttribute("error",
//                    "Invalid Email or Password");
//
//            return "admin-login";
//        }
//
//        List<Employee> employees =
//                adminService.getAllEmployees();
//
//        model.addAttribute("employees", employees);
//
//        return "admin-dashboard";
//    }
//}/
@Controller
public class AdminController {

    @Autowired
    private AdminService adminService;

    // LOGIN PAGE
    @GetMapping("/admin/login")
    public String adminLoginPage() {
        return "admin-login";
    }

    // LOGIN ACTION
    @PostMapping("/admin/login")
    public String adminLogin(@RequestParam String email,
                             @RequestParam String password,
                             Model model) {

        Admin admin = adminService.loginAdmin(email, password);

        if (admin == null) {
            model.addAttribute("error", "Invalid Email or Password");
            return "admin-login";
        }

        return "redirect:/admin/dashboard";
    }

    // DASHBOARD (IMPORTANT)
    @GetMapping("/admin/dashboard")
    public String dashboard(Model model) {
        List<Employee> employees = adminService.getAllEmployees();
        model.addAttribute("employees", employees);
        return "admin-dashboard";
    }

    // DELETE
    @PostMapping("/admin/delete/{id}")
    public String delete(@PathVariable Long id) {
        adminService.deleteEmployee(id);
        return "redirect:/admin/dashboard";
    }

    // UPDATE FORM
    @GetMapping("/admin/update/{id}")
    public String updateForm(@PathVariable Long id, Model model) {
        Employee emp = adminService.getEmployeeById(id);
        model.addAttribute("employee", emp);
        return "update-employee";
    }

    // UPDATE SUBMIT
    @PostMapping("/admin/update/{id}")
    public String update(@PathVariable Long id,
                         @ModelAttribute Employee emp) {
        adminService.updateEmployee(id, emp);
        return "redirect:/admin/dashboard";
    }
}