package com.graphql.client.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.graphql.client.dto.Item;
import com.graphql.client.dto.ItemRequestDTO;
import com.graphql.client.service.CatalogService;

@RestController
@RequestMapping("/catalog")
public class CatalogController {
	
	@Autowired
	private CatalogService catalogService;
	
	@GetMapping("/products")
	public List<Item>viewProducts(){
		return catalogService.viewProduct();
	}
	
	@GetMapping("/product/category")
	public List<Item> viewProductByCategory(@RequestParam String category){
		return catalogService.viewProductByCategory(category);
	}
	
	public  Item receiveNewShipment(@RequestBody ItemRequestDTO itemRequestDTO) {
		return catalogService.receiveNewShipment(itemRequestDTO);
	}

}
