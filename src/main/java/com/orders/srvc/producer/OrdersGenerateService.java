package com.orders.srvc.producer;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.orders.srvc.dto.Order;

@Service
public class OrdersGenerateService {
	
	@Autowired
	private OrdersProducerService ordersProducerService;
	
	 private static Random RAND = new Random();
	 private AtomicLong id = new AtomicLong();
	 List<Order> orders = new ArrayList<>();
	 
	 @Async
	 public List<Order> ordersGeneratesAndSend(int count) {
	     List<Order> orders = new ArrayList<>();
	     String[] sources = {"ONLINE", "STORE", "MOBILE_APP", "CALL_CENTER"}; // Predefined sources
	     String[] statuses = {"NEW", "CONFIRMED", "ACCEPTED"}; // Predefined statuses

	     for (int i = 0; i < count; i++) {
	         int x = RAND.nextInt(5) + 1;
	         Order order = new Order(id.incrementAndGet(), RAND.nextLong(100) + 1, RAND.nextLong(100) + 1, statuses[RAND.nextInt(sources.length)]);
	         order.setPrice(100 * x);
	         order.setProductCount(x);
	         order.setSource(sources[RAND.nextInt(sources.length)]); // Assign a random source
	         orders.add(order);
	         ordersProducerService.sendOrder(order);
	     }

	     return orders;
	 }

}
