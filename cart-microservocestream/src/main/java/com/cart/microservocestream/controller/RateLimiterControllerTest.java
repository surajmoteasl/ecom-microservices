package com.cart.microservocestream.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;

@RestController
public class RateLimiterControllerTest {

	@GetMapping("/stream/message")
	@RateLimiter(name = "myRateLimiter",fallbackMethod = "ratlimiterFallBack")
	public String rateLimiter() {
		return "Hello Rate Limiter";
	}
	
	public String ratlimiterFallBack(Exception exception) {
		return "FALL BACK";
	}
}
