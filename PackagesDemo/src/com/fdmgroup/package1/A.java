package com.fdmgroup.package1;

public class A {
	
	int defaultInt;
	private int privateInt;
	public int publicInt;
	protected int protectedInt;
	
	public void someMethod() {
		A a = new A();
		a.privateInt = 10;
		a.publicInt = 10;
		a.defaultInt = 10;
	}

}
