package com.cart.microservocestream.client.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import com.cart.microservocestream.client.UserServiceClient;

@Configuration
public class UserServiceClientConfig {

	@Bean
	UserServiceClient userServiceClient(@Qualifier("loadbalanced") RestClient.Builder builder) {
		RestClient restClient = builder.baseUrl("http://user-microservice").build();
		RestClientAdapter restClientAdapter = RestClientAdapter.create(restClient);
		HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builderFor(restClientAdapter).build();
		UserServiceClient userServiceClient = httpServiceProxyFactory.createClient(UserServiceClient.class);
		return userServiceClient;
	}
}
