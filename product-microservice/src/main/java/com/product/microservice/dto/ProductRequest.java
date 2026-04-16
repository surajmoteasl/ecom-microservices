package com.product.microservice.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ProductRequest {
	private String name;
	private String discription;
	private BigDecimal price;
	private Integer stockQantity;
	private String category;
	private String imageUrl;
}
