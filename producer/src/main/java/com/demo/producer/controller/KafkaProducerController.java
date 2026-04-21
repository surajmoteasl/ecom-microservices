package com.demo.producer.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.producer.pojo.RiderLocation;

@RestController
@RequestMapping("/api")
public class KafkaProducerController {

	private final KafkaTemplate<String, String> kafkaTemplate;
	private final KafkaTemplate<String, RiderLocation> kafkaTemplate1;

	public KafkaProducerController(KafkaTemplate<String, String> kafkaTemplate,
			KafkaTemplate<String, RiderLocation> kafkaTemplate1) {
		super();
		this.kafkaTemplate = kafkaTemplate;
		this.kafkaTemplate1 = kafkaTemplate1;
	}

	@PostMapping("/send")
	public String sendMessage(@RequestParam String message) {

		kafkaTemplate.send("my-topic", message);
		return "Messeage sent: " + message;
	}

	@PostMapping("/send/location")
	public ResponseEntity<RiderLocation> sendRiderLocation(@RequestBody RiderLocation riderLocation) {

		kafkaTemplate1.send("my-new-topic", riderLocation);
		return new ResponseEntity<RiderLocation>(riderLocation, HttpStatus.OK);
	}
}
