package com.ecom.notification.service;

import java.util.Map;

import com.ecom.notification.dto.OrderCreatedEvent;

public interface OrderEventConsumer {

	public void handelOrderEvent(OrderCreatedEvent orderEvent);
}
