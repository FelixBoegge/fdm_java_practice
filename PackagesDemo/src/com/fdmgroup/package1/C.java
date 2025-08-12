package com.fdmgroup.package1;

public class C {
	
	public void someMethod() {
		A a = new A();
//		a.privateInt = 10;
		a.publicInt = 10;
		a.defaultInt = 10;
		a.protectedInt = 10;
	}

}
