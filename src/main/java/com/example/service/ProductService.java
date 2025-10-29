package com.example.service;

import java.util.List;

import com.example.payload.ProductDto;

public interface ProductService {

	ProductDto addProduct(ProductDto productDto);

	ProductDto getProduct(Integer productId);

	List<ProductDto> getAllProducts();

	ProductDto updateProduct(ProductDto productDto, Integer productId);

	void deleteProduct(Integer productId);

}
