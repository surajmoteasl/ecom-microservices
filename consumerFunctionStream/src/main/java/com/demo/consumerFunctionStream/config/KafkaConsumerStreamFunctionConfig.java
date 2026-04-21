package com.demo.consumerFunctionStream.config;

import java.util.function.Consumer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.demo.consumerFunctionStream.pojo.RiderLocation;

@Configuration
public class KafkaConsumerStreamFunctionConfig {

	@Bean
	public Consumer<RiderLocation> readRiderLocation() {
		return (location) -> {
			System.out.println("Recived rider location: " + location);
		};
	}
}
