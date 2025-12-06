package com.example.employee_registration_producer.consumer;

import com.example.employee_registration_producer.domain.Employee;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class EmployeeRegistrationConsumer {

    @RabbitListener(queues = "${rabbitmq.queue.name}")
    public void consume(Employee employee) {
        System.out.println("Message received: "+employee);
    }

}
