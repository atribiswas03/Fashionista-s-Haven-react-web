package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.beans.Product;
import com.example.demo.dao.ProductRepository;

@Service
public class ProductService {

	@Autowired
	ProductRepository productRepository;
	
	public List<Product> getAllProducts()
	{
		return productRepository.findAll();
	}
	
	public Product addProduct (Product product) {
		return productRepository.save(product);
	}
	
	public Product getProduct (Integer id)
	{
		Product product = productRepository.findById(id).orElse(null);
		return product;
	}
	
	 public void deleteProduct(Integer id) 
	 {
		 productRepository.deleteById(id);
	 }
	 
	 public Product updateProduct(Product updatedProductData) 
	 {
	        return productRepository.save(updatedProductData);
	 }

	 public ResponseEntity<String> updateProductQuantity(Integer id, Integer stock) {
	        Product existingProduct = productRepository.findById(id).orElse(null);
	        if (existingProduct != null) {
	            existingProduct.setStock(stock);
	            productRepository.save(existingProduct);
	            return ResponseEntity.ok("Product quantity updated successfully");
	        } else {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found with id: " + id);
	        }
	    }
	 
	 public List<Product> getProductsByCategory(String category) {
	        return productRepository.findByCategory(category);
	    }
}