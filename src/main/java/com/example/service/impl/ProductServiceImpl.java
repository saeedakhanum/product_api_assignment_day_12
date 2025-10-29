package com.example.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.entity.Product;
import com.example.payload.ProductDto;
import com.example.repository.ProductRepository;
import com.example.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

	private ProductRepository productRepository;

	public ProductServiceImpl(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	@Override
	public ProductDto addProduct(ProductDto productDto) {
		Product savedProduct = productRepository.save(mapToEntity(productDto));
		return mapToDto(savedProduct);
	}

	@Override
	public ProductDto getProduct(Integer productId) {
		Product product = productRepository.findById(productId).orElse(null);
		return mapToDto(product);
	}

	@Override
	public List<ProductDto> getAllProducts() {
		List<Product> products = productRepository.findAll();
		return products.stream().map(product->mapToDto(product)).collect(Collectors.toList());
	}

	@Override
	public ProductDto updateProduct(ProductDto productDto,Integer productId) {
		Product product = productRepository.findById(productId).orElse(null);
		product.setName(productDto.getName());
		product.setPrice(productDto.getPrice());
		product.setDescription(productDto.getDescription());
		product.setImageUrl(productDto.getImageUrl());
		productRepository.save(product);
		return mapToDto(product);
	}

	@Override
	public void deleteProduct(Integer productId) {
		Product product = productRepository.findById(productId).orElse(null);
		productRepository.delete(product);
	}

	public Product mapToEntity(ProductDto dto) {
		Product product = new Product();
		product.setProductId(dto.getProductId());
		product.setName(dto.getName());
		product.setPrice(dto.getPrice());
		product.setDescription(dto.getDescription());
		product.setImageUrl(dto.getImageUrl());
		return product;
	}

	public ProductDto mapToDto(Product product) {
		ProductDto dto = new ProductDto();
		dto.setProductId(product.getProductId());
		dto.setName(product.getName());
		dto.setPrice(product.getPrice());
		dto.setDescription(product.getDescription());
		dto.setImageUrl(product.getImageUrl());
		return dto;
	}

}
