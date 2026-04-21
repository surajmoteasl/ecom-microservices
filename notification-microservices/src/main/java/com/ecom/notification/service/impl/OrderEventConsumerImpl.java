package com.ecom.notification.service.impl;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.ecom.notification.dto.OrderCreatedEvent;
import com.ecom.notification.service.OrderEventConsumer;

@Service
public class OrderEventConsumerImpl implements OrderEventConsumer {

	@Override
	@RabbitListener(queues = "${rabbitmq.queue.name}")
	public void handelOrderEvent(OrderCreatedEvent orderEvent) {
		System.out.println("order event " + orderEvent);
	}

}
