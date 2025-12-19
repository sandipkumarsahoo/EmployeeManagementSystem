package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // ADMIN only
    @PostMapping("/add")
    public Employee addEmployee(@RequestBody Employee emp) {
        if (!"ADMIN".equalsIgnoreCase(emp.getRole())) {
            throw new RuntimeException("Only ADMIN can add employees");
        }
        return service.save(emp);
    }

    // ADMIN + USER
    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAll();
    }

    // ADMIN only
    @PutMapping("/update/{id}")
    public Employee updateEmployee(@PathVariable Long id,
                                   @RequestBody Employee emp) {
    	
    	
        return service.update(id, emp);
    }

    // ADMIN only
    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        service.delete(id);
        return "Employee deleted successfully";
    }
}
