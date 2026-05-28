package com.grocery;

import java.util.Scanner;

public class Login {
	
	private final String username = "Raji";
	private final String password = "1234";
	
	public boolean authenticate() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Username: ");
		String user = sc.nextLine();
		
		System.out.println("Enter password: ");
		String pass = sc.nextLine();
		
		if(user.equals(username) && pass.equals(password)) {
			  
			System.out.println("Login Successfully/n");
			return true;
		}
		else {
			System.out.println("Invalid Credentials!");
			return false;
		}
	}

}
