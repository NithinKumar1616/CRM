package com.trasng.customer.service;

import com.trasng.customer.entity.Customer;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class EventPublisher {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void publishCustomerCreated(Customer customer) {
        Map<String, Object> event = new HashMap<>();
        event.put("eventId", "customer-" + customer.getId() + "-" + System.currentTimeMillis());
        event.put("eventType", "customer.created");
        event.put("customerId", customer.getId());
        event.put("customerName", customer.getName());
        event.put("customerEmail", customer.getEmail());
        event.put("region", customer.getRegion());
        event.put("timestamp", System.currentTimeMillis());
        
        rabbitTemplate.convertAndSend("trasng.exchange", "customer.created", event);
    }
}




