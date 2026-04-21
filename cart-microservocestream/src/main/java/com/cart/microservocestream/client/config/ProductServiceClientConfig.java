package com.cart.microservocestream.client.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import com.cart.microservocestream.client.ProductServiceClient;

@Configuration
public class ProductServiceClientConfig {

	@Bean
	ProductServiceClient productServiceClient(@Qualifier("loadbalanced") RestClient.Builder builder) {
		RestClient restClient = builder.baseUrl("http://product-microservice").build();
		RestClientAdapter restClientAdapter = RestClientAdapter.create(restClient);
		HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builderFor(restClientAdapter).build();
		ProductServiceClient productServiceClient = httpServiceProxyFactory.createClient(ProductServiceClient.class);
		return productServiceClient;
	}
}
