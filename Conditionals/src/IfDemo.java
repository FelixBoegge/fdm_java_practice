
public class IfDemo {

	public static void main(String[] args) {
		int priceOfMobile = 500;
		
		if(priceOfMobile < 150) {
			System.out.println("Mobile is cheap");
		} else if(priceOfMobile < 500) {
			System.out.println("Mobile is average priced");
		} else {
			System.out.println("Mobile is expensive");
		}
		
		int num1 = 128;
		int num2 = 128;
		if(num1 != num2) {
			System.out.println("numbers are not equal");
		} else {
			System.out.println("numbers are equal");
		}
		
		int number = 6;
		if(number >= 1 && number <= 10) {
			System.out.println("Number is between 1 and 10 including edge cases");
		} else {
			System.out.println("Number is not in range");
		}
		
		boolean flag = false;
		if(flag) {
			System.out.println("flag is true");
		} else {
			System.out.println("flag is false");
		}
	}
}
