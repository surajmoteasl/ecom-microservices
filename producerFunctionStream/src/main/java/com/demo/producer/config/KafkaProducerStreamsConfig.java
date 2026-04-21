package com.demo.producer.config;

import java.util.function.Supplier;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.demo.producer.pojo.RiderLocation;

@Configuration
public class KafkaProducerStreamsConfig {

	@Bean
	public Supplier<RiderLocation> sendRiderLocation() {
		return () -> {
			RiderLocation riderLocation = new RiderLocation("1557031", 11232.21, 222.22);
			System.out.println("sendding rider locatio: " + riderLocation);
			return riderLocation;
		};
	}
}
