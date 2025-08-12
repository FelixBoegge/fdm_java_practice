package com.fdmgroup.inheritanceExercises;

public class Runner {

	public static void main(String[] args) {
			AdminUser admin1 = new AdminUser("yasmym", "pass", "Yasmym Rodrigues");
			AdminUser admin2 = new AdminUser("felix", "pass", "Felix Bögge");
			Customer customer1 = new Customer("lerry", "pass", "Lerry Fitzpatrick");
			Customer customer2 = new Customer("harry", "pass", "Harry Potter");
			
			admin1.changePassword("false", "wrong");
			admin1.changePassword("right", "right");
			admin1.changePassword("password123", "password123");
			
			admin1.accessWebsite();
			customer1.accessWebsite();
			
			UserAccountManager manager = new UserAccountManager();
			manager.addUser(admin1);
			manager.addUser(admin2);
			manager.addUser(customer1);
			manager.addUser(customer2);
						
			manager.login("yasmym", "password123");
	}

}
