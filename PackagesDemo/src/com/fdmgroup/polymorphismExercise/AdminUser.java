package com.fdmgroup.polymorphismExercise;

public class AdminUser extends UserAccount {
	
	private static int minAdminPasswordLength;
	
	
	// constructor (derived from super-class)
	public AdminUser(String username, String password, String fullName) {
		super(username, password, fullName);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void accessWebsite() {
		System.out.println("Accessing website with admin rights");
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
	
	
	public void changePassword(String newPass, String confirmPass, UserAccount user) {
		user.changePassword(newPass, confirmPass);
		System.out.println("changed password for " + user);
	}
	

	
	// getter and setter
	public static int getMinAdminPasswordLength() {
		return minAdminPasswordLength;
	}

	public static void setMinAdminPasswordLength(int minAdminPasswordLength) {
		AdminUser.minAdminPasswordLength = minAdminPasswordLength;
	}
	
	
	
	

}
