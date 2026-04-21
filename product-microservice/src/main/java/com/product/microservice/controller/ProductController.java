package com.product.microservice.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.product.microservice.dto.ProductRequest;
import com.product.microservice.dto.ProductResponse;
import com.product.microservice.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	private final ProductService productService;

	// Constructor injection
	public ProductController(ProductService productService) {
		super();
		this.productService = productService;
	}

	@GetMapping
	ResponseEntity<List<ProductResponse>> fetchAllProduct() {
		List<ProductResponse> productResponse = productService.getAllProducts();
		return new ResponseEntity<List<ProductResponse>>(productResponse, HttpStatus.OK);
	}

	@GetMapping("/{id}")
	ResponseEntity<ProductResponse> getProductById(@PathVariable Long id) {
		ProductResponse productResponse = productService.getProductById(id);
		return new ResponseEntity<ProductResponse>(productResponse, HttpStatus.OK);
	}

	@PostMapping()
	ResponseEntity<String> createProduct(@RequestBody ProductRequest product) {
		ProductResponse productResponse = productService.createProduct(product);
		return new ResponseEntity<String>("product created successfully product id " + productResponse.getId(),
				HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	ResponseEntity<String> updateProduct(@RequestBody ProductRequest product, @PathVariable Long id) {
		ProductResponse productResponse = productService.updateProduct(product, id);
		return new ResponseEntity<String>("product UPDATED successfully product id " + productResponse.getId(),
				HttpStatus.OK);
	}

	@DeleteMapping("/{id}")
	ResponseEntity<String> deleteProduct(@PathVariable Long id) {
		productService.deleteProduct(id);
		return new ResponseEntity<String>("product DELETED successfully product id " + id, HttpStatus.OK);
	}
}
