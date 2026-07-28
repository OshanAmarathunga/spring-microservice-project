package com.employee.service;

import com.employee.client.PaymentClient;
import com.employee.entity.EmployeeEntity;
import com.employee.kafka.EmployeeProducer;
import com.employee.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{
    private final EmployeeRepository employeeRepository;
    private final PaymentClient paymentClient;
    private final EmployeeProducer employeeProducer;

    @Override
    public void saveEmployee(String name,String email) {
        EmployeeEntity e=new EmployeeEntity();
        e.setEmail("oshan@email.com");
        e.setName("oshan");
        //EmployeeEntity saved =employeeRepository.save(e);
        employeeProducer.sendEmployeeCreatedEvent(1010L);
        System.out.println("sent..............");
    }

    @Override
    public BigDecimal getEmployeePayment(Long empId) {
        return paymentClient.getPayment(empId);
    }
}
