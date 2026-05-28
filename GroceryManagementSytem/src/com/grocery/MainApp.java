package com.grocery;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {
    	System.out.println("Welcome to Grocery Management System");


        Scanner sc = new Scanner(System.in);
        Login login = new Login();
        GroceryStore store = new GroceryStore();
        Cart cart = new Cart();
        Payment payment = new Payment();

       
        if (!login.authenticate()) {
            System.out.println("Invalid Login. Exiting...");
            return;
        }
        
        while(true) {
        	System.out.println("Menu");
            System.out.println("1.view items 2.Add item to cart 3.view cart 4.select carry bag 5.payment method 6.exit");
            System.out.print("enter choice:");
            int choice=sc.nextInt();
            if(choice==1) {
            	store.viewItems();
            }
            else if(choice==2) {
            	System.out.print("enter item id:");
            	int id=sc.nextInt();
            	Item item=store.getItemById(id);
            	if (item != null) {
                  cart.addItem(item);
             } else {
                  System.out.println("Item not found!");
              }
            }
            else if(choice==3) {
            	cart.viewCart();
            }
            
            else if(choice==4) {
            	
            	System.out.println("1.plastic bag, 2.cardboard bag, 3.No bag");
            	System.out.print("choose carry bag:");
            	
            	int carry_bag=sc.nextInt();
            	if(carry_bag==1) {
            		System.out.println("plastic bag selected");
            	}
            	else if(carry_bag==2) {
            		System.out.println("cardboard bag selected");
            	}
            	else
            	{
            		System.out.println("No bag");
            	}
            	}
            else if(choice==5){
            	System.out.println("1.Upi 2.cash");
            	
            	System.out.println("choose payment method:");
            	int method=sc.nextInt();
            	
            	if(method==1) {
            		double total=cart.getTotalAmount();
                	payment.makePayment(total);
            		
            	}
            	else {
            		double total=cart.getTotalAmount();
                	payment.makePayment(total);
   
            	}
            	
                  }
            else {
				System.out.println("exit");
				break;
			}
            
        	
        }
        
   }
}