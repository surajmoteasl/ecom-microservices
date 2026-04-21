package com.cart.microservocestream.client.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.client.RestClient;

@Configuration
public class CommonConfiguration {
	@Bean
	@LoadBalanced
	@Qualifier("loadbalanced")
	RestClient.Builder restClientLoadBalancedBuilder() {
		return RestClient.builder();
	}
	@Bean
	@Primary
	@Qualifier("plain")
	RestClient.Builder restClientBuilder() {
		return RestClient.builder();
	}
}
