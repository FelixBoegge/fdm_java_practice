package com.fdmgroup;

import java.time.Duration;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

//@Component
public class MonoFluxDemo implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
		System.err.println("------------ Mono/ Flux Demo ------------");
		
		Mono.just("This is a Mono")
			.delaySubscription(Duration.ofMillis(2_000))
			.subscribe(item -> System.out.println(item));
		
		Flux.just(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
			.delayElements(Duration.ofMillis(250))
			.subscribe(item -> System.out.print(item));
		
		Flux.just(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
			.filter(number -> number % 2 == 0)
			.subscribe(item -> System.err.println(item));
	}

}
