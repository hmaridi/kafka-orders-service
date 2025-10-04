package com.orders.srvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.annotation.EnableKafkaStreams;
import org.springframework.kafka.config.KafkaStreamsConfiguration;
import org.springframework.kafka.config.StreamsBuilderFactoryBean;

@SpringBootApplication
@EnableKafka
public class KafkaOrdersServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkaOrdersServiceApplication.class, args);
	}

}
