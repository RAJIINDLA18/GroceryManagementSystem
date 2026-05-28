package com.grocery;

import java.util.ArrayList;

public class Cart {
	
	private ArrayList<Item> cartItems = new ArrayList<>();
	
//	 add items to cart......
	
	public void addItem(Item item) {
		
		cartItems.add(item);
		
		System.out.println("Item added to cart successfully");
	}
	
//	display cart items......
	
	public void viewCart() {
		
		if(cartItems.isEmpty()) {
			
			System.out.println("Cart is empty.");
			
			return;
		}
		
		System.out.println("/nItems in cart :");
		
		for (Item item : cartItems) {
			
			item.displayItem();
		}
		
	}
	
//	calculate total price......
	
	public double getTotalAmount() {
		
		double total = 0;
		
		for(Item item : cartItems) {
			
			total +=item.getPrice();
		}
		return total;
	}
	

}
