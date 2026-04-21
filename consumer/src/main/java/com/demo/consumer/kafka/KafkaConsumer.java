package com.demo.consumer.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.demo.consumer.pojo.RiderLocation;

@Component
public class KafkaConsumer {

	@KafkaListener(topics = "my-topic", groupId = "my-group-id")
	public void listen1(String message) {
		System.out.println("Message recived listen 1 : " + message);
	}

	// if consumer in same group only one will consume message
	@KafkaListener(topics = "my-topic", groupId = "my-group-id-1")
	public void listen2(String message) {
		System.out.println("Message recived listen 2 : " + message);
	}

	@KafkaListener(topics = "my-new-topic", groupId = "my-new-group-id")
	public void listenRiderLocation(RiderLocation riderLocation) {
		System.out.println("Message recived rider listener : " + riderLocation);
	}
}
