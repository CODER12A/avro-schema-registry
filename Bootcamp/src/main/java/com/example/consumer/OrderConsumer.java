package com.example.consumer;

import com.example.avro.OrderCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;


@Component
public class OrderConsumer {

    @KafkaListener(topics = "order-created-events", groupId = "order-consumer-group")
    public void consume(OrderCreatedEvent event) {
        // Print the contents of the received message to the console.
        System.out.println("=============================================");
        System.out.println(" Received OrderCreatedEvent via Kafka Consumer:");
        System.out.println("   Order ID: " + event.getOrderId());
        System.out.println("   Status:   " + event.getStatus());
        System.out.println("   Amount:   " + event.getAmount());
        System.out.println("=============================================");
    }
}
