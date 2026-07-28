package com.employee.controller;

import com.employee.dto.Employee;
import com.employee.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;


    @GetMapping("/employees")
    public List<Employee> getEmployees() {
//        return List.of(
//                new Employee(1L, "Oshan","oshan@Email.com"),
//                new Employee(2L, "John","john@email.com")
//        );
        employeeService.saveEmployee("dush","dush@email.com");
        System.out.println("incomming call....");
        return null;
    }

    @GetMapping("/employees/{empId}/payments")
    public BigDecimal getEmployees(@PathVariable Long empId) {
        return employeeService.getEmployeePayment(empId);
    }

}
