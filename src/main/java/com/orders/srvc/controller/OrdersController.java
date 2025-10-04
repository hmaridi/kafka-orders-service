package com.orders.srvc.controller;

import java.util.ArrayList;
import java.util.List;

import org.apache.kafka.streams.StoreQueryParameters;
import org.apache.kafka.streams.state.KeyValueIterator;
import org.apache.kafka.streams.state.QueryableStoreTypes;
import org.apache.kafka.streams.state.ReadOnlyKeyValueStore;
import org.springframework.kafka.config.StreamsBuilderFactoryBean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.orders.srvc.dto.Order;
import com.orders.srvc.producer.OrdersGenerateService;

@RestController
@RequestMapping("/orders")
public class OrdersController {
	
	private final OrdersGenerateService ordersGenerateService;
	private final StreamsBuilderFactoryBean kafkaStreamsFactory;
	
	public OrdersController(OrdersGenerateService ordersGenerateService,StreamsBuilderFactoryBean kafkaStreamsFactory) {
		super();
		this.ordersGenerateService = ordersGenerateService;
		this.kafkaStreamsFactory=kafkaStreamsFactory;
	}

	@GetMapping("/generate/{count}")
    public List<Order> generateOrders(@PathVariable("count") int count) {
        return ordersGenerateService.ordersGeneratesAndSend(count);
    }
	
	@GetMapping
    public List<Order> all() {
        List<Order> orders = new ArrayList<>();
        ReadOnlyKeyValueStore<Long, Order> store = kafkaStreamsFactory
                .getKafkaStreams()
                .store(StoreQueryParameters.fromNameAndType(
                        "orders-store",
                        QueryableStoreTypes.keyValueStore()));
        KeyValueIterator<Long, Order> it = store.all();
        it.forEachRemaining(kv -> orders.add(kv.value));
        return orders;
    }

}
