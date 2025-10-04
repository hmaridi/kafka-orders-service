
package com.orders.srvc.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

import com.orders.srvc.dto.Order;

import org.springframework.kafka.support.KafkaHeaders;

@Service
public class OrdersConsumerService {

    @KafkaListener(topics = "orders-topic", groupId = "orders-group")
    public void processOrder(Order order, @Header(KafkaHeaders.RECEIVED_TOPIC) String topic) {
    	 System.out.println("Received order: " + order + " from topic: " + topic);
         System.out.println("Processed order successfully: " + order.getId());

    }
    

}
