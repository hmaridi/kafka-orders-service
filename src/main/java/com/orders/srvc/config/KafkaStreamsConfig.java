package com.orders.srvc.config;

import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.common.utils.Bytes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.Consumed;
import org.apache.kafka.streams.kstream.KTable;
import org.apache.kafka.streams.kstream.Materialized;
import org.apache.kafka.streams.state.KeyValueStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafkaStreams;

import com.orders.srvc.dto.Order;

@Configuration
@EnableKafkaStreams
public class KafkaStreamsConfig {

	@Bean(name = "orders-store")
	public KTable<Long, Order> kTable(StreamsBuilder builder) {
	    return builder.table(
	        "orders-topic",
	        Consumed.with(Serdes.Long(), new JsonSerde<>(Order.class)),
	        Materialized.<Long, Order, KeyValueStore<Bytes, byte[]>>as("orders-store") // store name
	            .withKeySerde(Serdes.Long())
	            .withValueSerde(new JsonSerde<>(Order.class))
	    );
	}
}
