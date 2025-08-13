package com.bootcamp;

import com.example.avro.OrderCreatedEvent;
import com.example.producer.OrderProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * This class creates a REST endpoint that listens for web requests.
 * When a POST request is made to /send, it creates and sends an order event.
 */
@RestController
public class Controller {

    // Spring injects the OrderProducer bean so we can use it.
    @Autowired
    private OrderProducer orderProducer;

    /**
     * This method handles POST requests to the /send endpoint.
     * @return A confirmation message.
     */
    @PostMapping("/send")
    public String sendOrder() {
        // Create a new order event with a random ID.
        String orderId = UUID.randomUUID().toString();
        OrderCreatedEvent event = new OrderCreatedEvent(orderId, "CREATED", 250.75);

        // Use the producer to send the event to Kafka.
        orderProducer.sendOrderCreatedEvent(event);

        String message = "Successfully sent event with Order ID: " + orderId;
        System.out.println(message);
        return message;
    }
}