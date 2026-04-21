package com.product.microservice.service;

import java.util.List;

import com.product.microservice.dto.ProductRequest;
import com.product.microservice.dto.ProductResponse;

public interface ProductService {

	ProductResponse createProduct(ProductRequest request);

	ProductResponse updateProduct(ProductRequest product, Long id);

	List<ProductResponse> getAllProducts();

	void deleteProduct(Long id);

	ProductResponse getProductById(Long productId);

}
