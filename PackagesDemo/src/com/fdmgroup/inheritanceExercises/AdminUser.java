package com.fdmgroup.inheritanceExercises;

public class AdminUser extends UserAccount {
	
	// constructor (derived from super-class)
	public AdminUser(String username, String password, String fullName) {
		super(username, password, fullName);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void accessWebsite() {
		System.out.println("Accessing website with admin rights");
	}

}
