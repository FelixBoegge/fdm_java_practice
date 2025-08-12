package com.fdmgroup.polymorphismExercise;

import java.util.ArrayList;

public class UserAccountManager{
	
	private ArrayList<UserAccount> userAccounts = new ArrayList<>();
	
	public void addUser(UserAccount user) {
		userAccounts.add(user);
	}
	
	public boolean login(String username, String password) {
		for (UserAccount userAccount:userAccounts) {
			if (userAccount.getUsername() == username) {
				if (userAccount.getPassword() == password) {
					System.out.println("login successful");
					return true;
				}
			}
		}
		System.out.println("login denied (wrong username or password)");
		return false;
	}

}
