package com.batch1.batch1.controller;

import com.batch1.batch1.entity.Employee;
import com.batch1.batch1.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    // Open Add Employee Form
    @GetMapping("/add-employee")
    public String addEmployee() {
        return "add-employee-form";
    }

    // Save Employee
    @PostMapping("/employees/save")
    public String saveEmployee(@ModelAttribute Employee employee) {
        employeeService.saveEmployee(employee);
        return "redirect:/employees";
    }

    // Display All Employees
    @GetMapping("/employees")
    public String getAllEmployees(Model model) {
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "employees";
    }

    // Test API
    @GetMapping("/hello")
    @ResponseBody
    public String hello() {
        return "Hello World";
    }
}