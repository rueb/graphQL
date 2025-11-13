package com.graphql.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.graphql.entity.Product;
import com.graphql.repository.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository productRepository;
	
	public List<Product>getProducts(){
		return productRepository.findAll();
	}
	
	public List<Product>getProductsByCategory(String category){
		return productRepository.findByCategory(category);
	}
	
	// sales team : update the stock of a product in (IS)
	
	public Product updateStock(int id,int quantity) {
	Product existingProduct =	productRepository.findById(id).orElseThrow(()-> new RuntimeException("product not found with id "+id));
	existingProduct.setStock(quantity);
	return productRepository.save(existingProduct);
	}
	
	// warehouse : recieve new shipment
	public Product recieveNewShipment(int id,int qunatity) {
		Product existingProduct =	productRepository.findById(id).orElseThrow(()-> new RuntimeException("product not found with id "+id));
		existingProduct.setStock(existingProduct.getStock()+qunatity);
		return productRepository.save(existingProduct);
	}

}
