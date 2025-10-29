package com.example.controller;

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

import com.example.payload.ProductDto;
import com.example.service.ProductService;

@RestController
@RequestMapping("/api")
public class ProductController {

	private ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	// add product
	@PostMapping("/product")
	public ResponseEntity<ProductDto> addProduct(@RequestBody ProductDto productDto) {
		ProductDto product = productService.addProduct(productDto);
		return new ResponseEntity<>(product, HttpStatus.CREATED);
	}

	@GetMapping("/product/{productId}")
	public ResponseEntity<ProductDto> getProduct(@PathVariable("productId") Integer productId) {
		ProductDto product = productService.getProduct(productId);
		return new ResponseEntity<>(product, HttpStatus.OK);
	}

	@GetMapping("/products")
	public ResponseEntity<List<ProductDto>> getAllProducts() {
		return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
	}

	@PutMapping("/product/{productId}")
	public ResponseEntity<ProductDto> updateProduct(@RequestBody ProductDto productDto, @PathVariable("productId") Integer productId) {
		return new ResponseEntity<>(productService.updateProduct(productDto, productId), HttpStatus.OK);
	}

	@DeleteMapping("/product/{productId}")
	public ResponseEntity<String> deleteMapping(@PathVariable("productId") Integer productId){
		productService.deleteProduct(productId);
		return new ResponseEntity<String>("product is deleted successfully",HttpStatus.OK);
	}
}
