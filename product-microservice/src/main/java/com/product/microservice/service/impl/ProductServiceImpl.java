package com.product.microservice.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.product.microservice.dto.ProductRequest;
import com.product.microservice.dto.ProductResponse;
import com.product.microservice.entity.Product;
import com.product.microservice.repository.ProductRepository;
import com.product.microservice.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

	private final ProductRepository productRepository;

	// constructor injection
	public ProductServiceImpl(ProductRepository productRepository) {
		super();
		this.productRepository = productRepository;
	}

	@Override
	public ProductResponse createProduct(ProductRequest productRequest) {

		Product product = new Product();
		return mapProductToProductResponse(productRepository.save(mapProductRequestToProduct(product, productRequest)));
	}

	@Override
	public ProductResponse updateProduct(ProductRequest productRequest, Long id) {
		Product existingProduct = productRepository.findById(id).get();
		Product productUpdate = mapProductRequestToProduct(existingProduct, productRequest);
		ProductResponse updatedProductResponse = mapProductToProductResponse(productRepository.save(productUpdate));
		return updatedProductResponse;
	}

	Product mapProductRequestToProduct(Product product, ProductRequest request) {
		product.setName(request.getName());
		product.setPrice(request.getPrice());
		product.setImageUrl(request.getImageUrl());
		product.setDiscription(request.getDiscription());
		product.setStockQantity(request.getStockQantity());
		product.setCategory(request.getCategory());
		return product;
	}

	ProductResponse mapProductToProductResponse(Product product) {
		ProductResponse productResponse = new ProductResponse();
		productResponse.setId(product.getId());
		productResponse.setName(product.getName());
		productResponse.setDiscription(product.getDiscription());
		productResponse.setCategory(product.getCategory());
		productResponse.setImageUrl(product.getImageUrl());
		productResponse.setPrice(product.getPrice());
		productResponse.setStockQantity(product.getStockQantity());
		productResponse.setActive(product.getActive());
		return productResponse;
	}

	@Override
	public List<ProductResponse> getAllProducts() {
		return productRepository.findAll().stream().map(product -> mapProductToProductResponse(product))
				.collect(Collectors.toList());

	}

	@Override
	public void deleteProduct(Long id) {
		productRepository.deleteById(id);
	}

	@Override
	public ProductResponse getProductById(Long productId) {
		return mapProductToProductResponse(productRepository.findById(productId).get());
	}

}
