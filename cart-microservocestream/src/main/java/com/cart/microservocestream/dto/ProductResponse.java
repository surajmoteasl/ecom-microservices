package com.cart.microservocestream.dto;

import java.math.BigDecimal;

import lombok.Data;
@Data
public class ProductResponse {
	private Long id;
	private String name;
	private String discription;
	private BigDecimal price;
	private Integer stockQantity;
	private String category;
	private String imageUrl;
	private Boolean active;
}
