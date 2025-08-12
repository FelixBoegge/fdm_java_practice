package com.example.demo.view;

import org.springframework.stereotype.Component;

@Component("consoleBasedView")
public class ConsoleBasedView implements View{

	@Override
	public String getInput() {
		System.out.println("Getting input from console");
		return "UsernameAndPassword";
	}

}
