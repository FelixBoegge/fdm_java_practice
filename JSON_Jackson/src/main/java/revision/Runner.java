package revision;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.swing.event.ListDataEvent;

public class Runner {

	public static void main(String[] args) {
//		String b = "hello World!";
//		String a = b;
		
		
		String b = new String("b");
		String c = "b";
		String d = new String("b");
		
		ArrayList<Vehicle> vehicleList = new ArrayList<>();
		Transportation transportation = new Transportation();
		Vehicle vehicle = new Vehicle(1);
		Car car = new Car(1);
		
		vehicleList.add(vehicle);
		vehicleList.add(car);
//		vehicleList.add(transportation);
		
		HashMap<String, String> map = new HashMap<>();
		String string = new String("");
		Set<String> set = new HashSet<>();
		
		int[] array = {1,2};
		new Book();
//		Double x = 2.5;
//		new List();
		
		
		Vehicle upcastCar = car;
		Car car2 = (Car)upcastCar;
		System.out.println(car2.carName);
		
		new HashMap<double[],Integer>();
		new HashMap<String,ArrayList>();
//		new HashMap<double,Integer>();
		new HashMap<Integer,HashMap<Integer,String>>();
		
		Math.copySign(0, 0);
		
		Object object = new Object();
		
//		object.equals(car);
//		object.toString();
//		object.hashCode();
//		try {
//			object.wait();
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		object.notify();
//		object.notifyAll();
//		object.add();
//		object.get();
		
		char x = 'a';
		switch (x) {
		case 'a': 
			System.out.println("a");
		case 'b': 
			System.out.println("b");
		case 'c': 
			System.out.println("c");
			break;
		case 'd': 
			System.out.println("d");
		default:
			System.out.println("x");
		}
		test(5);
	}
	
	public static void test(byte x)  {
		System.out.println("byte");
	}
	
	public static void test(short x)  {
		System.out.println("short");
	}
	
	public static void test(long x)  {
		System.out.println("long");
	}

}
