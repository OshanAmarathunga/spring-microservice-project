package com.employee.kafka;

import com.employee.event.EmployeeCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeProducer {
    private final KafkaTemplate<String, EmployeeCreatedEvent> kafkaTemplate;

    public void sendEmployeeCreatedEvent(Long employeeId){
        EmployeeCreatedEvent event=new EmployeeCreatedEvent(employeeId);
        kafkaTemplate.send(
                "employee-created",//topic
                event);

    }
}
