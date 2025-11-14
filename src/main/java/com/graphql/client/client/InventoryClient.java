package com.graphql.client.client;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.client.HttpGraphQlClient;
import org.springframework.stereotype.Component;

import com.graphql.client.dto.Item;
import com.graphql.client.dto.ItemRequestDTO;

@Component
public class InventoryClient {

	@Autowired
	private HttpGraphQlClient httpGraphQlClient;
	
	public List<Item>viewProducts(){
		 String graphQLQuery = "query GetProducts {\n" +
	                "    getProducts {\n" +
	                "        name\n" +
	                "        price\n" +
	                "    }\n" +
	                "}";
		return httpGraphQlClient.document(graphQLQuery)
				.retrieve("getProduct")
				.toEntityList(Item.class).block(); 
	}
	
	public List<Item>viewProductByCategory(String category){
	     String graphQLQuery = String.format("query GetProductsByCategory {\n" +
	                "    getProductsByCategory(category: \"%s\") {\n" +
	                "        name\n" +
	                "        category\n" +
	                "        price\n" +
	                "        stock\n" +
	                "    }\n" +
	                "}\n", category);
	     return httpGraphQlClient.document(graphQLQuery)
	    		 .retrieve("getProductsByCategory")
	    		 .toEntityList(Item.class).block();
	}
	
	public Item receiveNewShipment(ItemRequestDTO itemRequestDTO) {
		  String graphQlQuery = String.format("mutation ReceiveNewShipment {\n" +
	                "    receiveNewShipment(id: \"%s\", quantity: %d) {\n" +
	                "        name\n" +
	                "        price\n" +
	                "        stock\n" +
	                "    }\n" +
	                "}\n", itemRequestDTO.getId(), itemRequestDTO.getQty());
		  return httpGraphQlClient.document(graphQlQuery)
				  .retrieve("receiveNewShipment")
				  .toEntity(Item.class).block();
		  
	}
}
