package com.fdmgroup.polymorphismExercise;

public class Customer extends UserAccount {
	
	private static int minAdminPasswordLength;

	
	// constructor (derived from super-class)
	public Customer(String username, String password, String fullName) {
		super(username, password, fullName);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void accessWebsite() {
		System.out.println("Accessing website as customer");
	}

	public static int getMinAdminPasswordLength() {
		return minAdminPasswordLength;
	}

	public static void setMinAdminPasswordLength(int minAdminPasswordLength) {
		Customer.minAdminPasswordLength = minAdminPasswordLength;
	}
	
	@Override
	public boolean changePassword(String newPass, String confirmPass) {
		if (newPass.length() >= minAdminPasswordLength) {
			if (newPass == confirmPass) {
				this.password = newPass;
				System.out.println("password was changed");
				return true;
			}
			System.out.println("new passwords did not match!");
			return false;
		}
		System.out.println("new password is to short!");
		return false;
	}

}
