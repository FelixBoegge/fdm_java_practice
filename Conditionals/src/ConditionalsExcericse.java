
public class ConditionalsExcericse {

	public static void main(String[] args) {
		//1.1 / 1.2 / 1.3
		String alienColor = "blue";
		if(alienColor == "green") {
			System.out.println("Player just earned 5 points.");
		} else if(alienColor == "red") {
			System.out.println("Player just earned 10 points.");
		} else if(alienColor == "yellow") {
			System.out.println("Player just earned 15 points.");
		} else {
			System.out.println("Invalid alien color.");
		}
		
		//1.4
		int age = 70;
		if(age < 2) {
			System.out.println("Person is a baby.");
		} else if(age >= 2 && age < 4) {
			System.out.println("Person is a toddler.");
		} else if(age >= 4 && age < 13) {
			System.out.println("Person is a child.");
		} else if(age >= 13 && age < 20) {
			System.out.println("Person is a teenager.");
		} else if(age >= 20 && age < 65) {
			System.out.println("Person is a working age adult.");
		} else if(age >= 65) {
			System.out.println("Person is a pensioner.");
		}
		
		//1.5
		int salary = 10000;
		if(salary > 150000) {
			System.out.println("Your tax rate is 45%");
		} else if(salary > 50000 && salary <= 150000) {
			System.out.println("Your tax rate is 40%");
		} else if(salary > 12500 && salary <= 50000) {
			System.out.println("Your tax rate is 20%");
		} else if(salary <= 12500) {
			System.out.println("Your tax rate is 0%");
		}
		
		//2.1
		int accountNumber = 24345638;
		if(accountNumber >= 10000000 && accountNumber <= 99999999) {
			System.out.println("Valid account number");
		} else {
			System.out.println("Invalid account number");
		}
		
		//2.2 / 2.3
		String airlineCode = "BA1234";
		if(airlineCode.substring(0, 2).equals("BA") || airlineCode.substring(0, 2).equals("LH") || airlineCode.substring(0, 2).equals("FR")) {
			System.out.println("valid airline");
		} else {
			System.out.println("not valid airline");
		}
		
		//2.4
		String airline = airlineCode.substring(0, 2);
		switch(airline) {
		case "LH":
			System.out.println("valid airline");
			break;
		case "FR":
			System.out.println("valid airline");
			break;
		case "BA":
			System.out.println("valid airline");
			break;
		default:
			System.out.println("not valid airline");
			break;
		}
		
		//2.5
		boolean validPassport = true;
		boolean validDrivingLicence = false;
		if(validPassport || validDrivingLicence) {
			System.out.println("id verified");
		} else {
			System.out.println("unable to verify id");
		}
		
		//2.6
		boolean hasLicence = true;
		boolean isDead = false;
		boolean hasPassedEyeTest = true;
		if(hasLicence && !isDead && hasPassedEyeTest) {
			System.out.println("can still drive");
		} else {
			System.out.println("not licenced to drive");
		}
	}

}
