package com.app.ecom.service;

import java.util.List;

import com.app.ecom.dto.ProductRequest;
import com.app.ecom.dto.ProductResponse;

public interface ProductService {

	ProductResponse createProduct(ProductRequest request);

	ProductResponse updateProduct(ProductRequest product, Long id);

	List<ProductResponse> getAllProducts();

	void deleteProduct(Long id);

}
