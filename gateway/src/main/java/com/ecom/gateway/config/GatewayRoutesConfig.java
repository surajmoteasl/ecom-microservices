package com.ecom.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRoutesConfig {

	@Bean
	public RouteLocator customRoutes(RouteLocatorBuilder builder) {

		return builder.routes()

				// USER SERVICE
				.route("user-microservice", r -> r.path("/api/users", "/api/users/**").filters(
						f -> f.circuitBreaker(c -> c.setName("ecomBraker").setFallbackUri("forward:/fallback/users")))
						.uri("lb://user-microservice"))

				// PRODUCT SERVICE
				.route("product-microservice",
						r -> r.path("/api/products", "/api/products/**").uri("lb://product-microservice"))

				// CART + ORDER SERVICE
				.route("cart-microservice",
						r -> r.path("/api/cart/**", "/api/orders/**", "/api/orders", "/message")
								.uri("lb://cart-microservice"))
				// CART + ORDER SERVICE cart-microservocestream
				.route("cart-microservocestream",
						r -> r.path("/stream/api/cart/**", "/stream/api/orders/**", "/stream/api/orders", "/stream/message")
								.uri("lb://cart-microservocestream"))
				.build();
	}
}