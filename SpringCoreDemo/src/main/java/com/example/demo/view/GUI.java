package com.example.demo.view;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Primary
@Scope("singleton")
public class GUI implements View{

	@Override
	public String getInput() {
		System.out.println("Getting input from GUI");
		return "UsernameAndPassword";
	}

}
