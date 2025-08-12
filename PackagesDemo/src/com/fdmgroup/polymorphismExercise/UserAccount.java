package com.fdmgroup.polymorphismExercise;

public abstract class UserAccount {
	
	// attributes
	private String username;
	protected String password;
	private String fullName;
	
	//constructor
	public UserAccount(String username, String password, String fullName) {
		super();
		this.username = username;
		this.password = password;
		this.fullName = fullName;
	}
	
	
	
	// methods
	public boolean changePassword(String newPass, String confirmPass) {
		if (newPass == confirmPass) {
			this.password = newPass;
			System.out.println("password was changed");
			return true;
		}
		System.out.println("new passwords did not match!");
		return false;
	}
		
	public abstract void accessWebsite();
	
	
	// getters and setters
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

}
