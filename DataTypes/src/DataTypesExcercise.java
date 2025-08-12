
public class DataTypesExcercise {

	public static void main(String[] args) {
		//1.1
		String s = "Hello World";
		System.out.println(s);
		
		//1.2
		String firstName = "Felix";
		String lastName = "Bögge";
		String fullName = firstName + " " + lastName;
		System.out.println(fullName);
		
		//1.3
		String person = "John";
		String messege = "Hello " + person + ", would you like to learn Java today?";
		System.out.println(messege);
		
		//1.4
		System.out.println(fullName.length());
		System.out.println(fullName.toUpperCase());
		System.out.println(fullName.charAt(0));
		System.out.println(fullName.charAt(fullName.length()-1));
		
		//1.5
		String st = "this is a sentence";
		System.out.println(st.indexOf(" "));
		System.out.println(st.lastIndexOf(" "));
		System.out.println(st.indexOf("x"));
		System.out.println(st.substring(0, 5));
		System.out.println(st.substring(10));
		System.out.println(st.substring(5, 9));
		System.out.println(st.contains("a"));
		System.out.println(st.contains("x"));
		String question = "is " + st + "?";
		System.out.println(question);
		System.out.println(question.replaceFirst("t", "T"));
		
		//2.1
		int favNumber = 8;
		String messge = "My favourite number is " + favNumber;
		System.out.println(messge);
		
		//2.2
		int x = 5;
		int y = 3;
		System.out.println(x + y);
		
		//2.3
		int counter = 0;
		counter++;
		counter += 5;
		counter--;
		counter -=2;
		counter *=2;
		System.out.println(counter);
		
		//2.4
		int a = 5;
		int b = 2;
		double c = 5;
		double d = 2;
		System.out.println(a / b);
		System.out.println(c / d);
		System.out.println(c / b);
		System.out.println(a / d);
		
		//3.1
		char letter = 'a';
		int code = 98;
		System.out.println((int) letter);
		System.out.println((char) code);
		System.out.println((char) 36);
		
		//3.2
		System.out.println(((int) 'c') - ((int) 'a'));
		System.out.println(((int) 'z') - ((int) 'a'));
		
		//3.3
		char char1 = 'x';
		char char2 = 'y';
		char char3 = 'z';
		String string1 = "z";
		String string2 = "y";
		System.out.println(char1 + char2 + char3);
		System.out.println(char1 + char2 + string2);
		System.out.println(char1 + string1 + char3);
		
		//4.1
		String number1 = "5";
		String number2 = "3";
		int Int1 = Integer.parseInt(number1);
		int Int2 = Integer.parseInt(number2);
		System.out.println(Int1 + Int2);
		
		//4.2
		String number3 = "5.3";
		String number4 = "3.2";
		double Double1 = Double.parseDouble(number3);
		double Double2 = Double.parseDouble(number4);
		System.out.println(Double1 + Double2);
		
		//4.3
		String st1 = "abc11";
		String st2 = "9xyz";
		String st3 = "abc7xyz";
		int value1 = Integer.parseInt(st1.substring(3));
		int value2 = Integer.parseInt(st2.substring(0, 1));
		int value3 = Integer.parseInt(st3.substring(3, 4));
		System.out.println(value1 + value2 + value3);
	}

}
