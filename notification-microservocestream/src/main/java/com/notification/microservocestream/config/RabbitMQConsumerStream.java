package com.notification.microservocestream.config;

import java.util.function.Consumer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.notification.microservocestream.dto.OrderCreatedEvent;

import lombok.extern.slf4j.Slf4j;

@Configuration
@Slf4j
public class RabbitMQConsumerStream {
	@Bean
	public Consumer<OrderCreatedEvent> orderCreated() {
		return event -> {
			log.info("Recived order message id {} ", event.getId());
			log.info("Recived order message {} ", event);

		};
	}
}
