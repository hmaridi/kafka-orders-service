package com.orders.srvc.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.orders.srvc.dto.Order;

@Service
public class OrdersProducerService {

	private final KafkaTemplate<String, Order> kafkaTemplate;	
	private static final String ORDERS_TOPIC = "orders-topic";
	
    public OrdersProducerService(KafkaTemplate<String, Order> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(Order order) {
        kafkaTemplate.send(ORDERS_TOPIC, order);
        System.out.println("Sent order to Kafka: " + order);
    }
    
}
