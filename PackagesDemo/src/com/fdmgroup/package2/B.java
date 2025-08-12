package com.fdmgroup.package2;

import com.fdmgroup.package1.A;

public class B {
	
	public void someMethod() {
		A a = new A();
//		a.privateInt = 10;
		a.publicInt = 10;
//		a.defaultInt = 10;
//		a.protectedInt = 10;
	}

}
