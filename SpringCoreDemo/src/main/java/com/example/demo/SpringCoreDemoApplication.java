package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.demo.controller.LoginController;
import com.example.demo.view.View;

//@SpringBootApplication
public class SpringCoreDemoApplication {

	public static void main(String[] args) {
		//SpringApplication.run(SpringCoreDemoApplication.class, args);
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
		
//		LoginController loginController = context.getBean(LoginController.class);
//		loginController.handle();
		
		View view = context.getBean(View.class);
		System.out.println(view);
		
		View view1 = context.getBean(View.class);
		System.out.println(view1);
		
		context.close();
	}

}
