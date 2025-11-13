package com.graphql;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.graphql.entity.Product;
import com.graphql.repository.ProductRepository;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class InvemtoryServiceApplication {
	@Autowired
	private ProductRepository productRepository;
/**
	@PostConstruct
	public void initDB() {
		List<Product> products = Stream.of(
		new Product("laptop","Electronics",799.99f,50),
		new Product("Smartphone","Electronics",339.99f,120),
		new Product("Office Chair","Furniture",99.99f,90),
		new Product("Desk Lamo","Furniture",199.79f,70),
		new Product("Watter Bottle","Accessories",49.99f,10)
	).collect(Collectors.toList());
		productRepository.saveAll(products);
		
	}*/
	public static void main(String[] args) {
		SpringApplication.run(InvemtoryServiceApplication.class, args);
	}

}

