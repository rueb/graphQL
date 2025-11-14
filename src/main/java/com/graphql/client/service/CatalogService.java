package com.graphql.client.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.graphql.client.client.InventoryClient;
import com.graphql.client.dto.Item;
import com.graphql.client.dto.ItemRequestDTO;

@Service
public class CatalogService {

	@Autowired
	private InventoryClient inventoryClient;
	
	public List<Item>viewProduct(){
		return inventoryClient.viewProducts();
	}
	
	public List<Item>viewProductByCategory(String category){
		return inventoryClient.viewProductByCategory(category);
	}
	
	public Item receiveNewShipment(ItemRequestDTO itemRequestDTO) {
		return inventoryClient.receiveNewShipment(itemRequestDTO);
	}
}
