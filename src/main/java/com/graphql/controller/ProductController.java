package com.graphql.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.graphql.entity.Product;
import com.graphql.service.ProductService;

//@RestController
//@RequestMapping("/products")
@Controller
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	/*  API REST
	@GetMapping
	public List<Product>getProducts(){
		return productService.getProducts();
	}
	
	@GetMapping("/{category}")
	public List<Product>getProductByCategory(@PathVariable  String category){
		return productService.getProductsByCategory(category);
	}**/
	
	// GRAPHQL
	@QueryMapping
	public List<Product>getProducts(){
		return productService.getProducts();
	}
	
	@QueryMapping
	public List<Product>getProductByCategory(@Argument String category){
		return productService.getProductsByCategory(category);
	}
	
	@MutationMapping
	public Product updateStock(@Argument int id,@Argument int quantity) {
		return productService.updateStock(id, quantity);
	}
	
	@MutationMapping
	public Product recieveNewShipment(@Argument int id,@Argument int quantity) {
		return productService.recieveNewShipment(id, quantity);
	}

}
