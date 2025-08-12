import java.util.Scanner;

public class WhileDemo {

	public static void main(String[] args) {
		int score = 0;
		
		while (score < 20) {
			score += (int) (Math.random() * 10);
			System.out.println("score is " + score);
		}
		
		Scanner scanner = new Scanner(System.in);
		String password = "";
		
		while (password.length() < 6) {
			System.out.println("Choose a new password of atleast 6 characters");
			password = scanner.nextLine();
		}
		System.out.println("Your new password is: " + password);
		scanner.close();
	}

}
