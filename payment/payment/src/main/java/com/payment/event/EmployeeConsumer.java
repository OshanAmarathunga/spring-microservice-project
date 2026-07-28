package com.payment.event;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class EmployeeConsumer {
    public EmployeeConsumer(){
        System.out.println("EmployeeConsumer created");
    }


    @KafkaListener(
            topics = "employee-created",
            groupId = "payment-service-n"
    )
    public void consume(EmployeeCreatedEvent event){

        System.out.println("=======================");
        System.out.println("Kafka message received");
        System.out.println(event.getEmployeeId());
        System.out.println("=======================");
    }
}
