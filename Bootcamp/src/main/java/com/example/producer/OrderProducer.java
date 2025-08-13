package com.example.producer;

import com.example.avro.OrderCreatedEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

// 1. Make this class a Spring component
@Component
public class OrderProducer {

    // The topic name where events will be sent
    private static final String TOPIC = "order-created-events";

    // 2. Inject Spring's KafkaTemplate instead of creating your own producer
    @Autowired
    private KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

    // 3. Create the method that your main application class is trying to call
    public void sendOrderCreatedEvent(OrderCreatedEvent event) {
        // Use the injected KafkaTemplate to send the message
        // The key is the orderId, and the value is the event object itself
        this.kafkaTemplate.send(TOPIC, event.getOrderId().toString(), event);
        System.out.println("Sent OrderCreatedEvent: " + event);
    }
}
