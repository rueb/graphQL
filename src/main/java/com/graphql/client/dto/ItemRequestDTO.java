package com.graphql.client.dto;

public class ItemRequestDTO {
	
	private int id;
	private int qty;
	
	public ItemRequestDTO() {
		
	}

	public ItemRequestDTO(int id, int qty) {
		super();
		this.id = id;
		this.qty = qty;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}
	
	

}
