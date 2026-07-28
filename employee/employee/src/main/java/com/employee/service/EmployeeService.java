package com.employee.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public interface EmployeeService {
    public void saveEmployee(String name,String email);
    public BigDecimal getEmployeePayment(Long empId);

}
