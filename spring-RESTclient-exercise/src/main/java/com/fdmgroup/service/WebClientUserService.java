package com.fdmgroup.service;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;

import com.fdmgroup.exception.WebClientExceptionFilter;
import com.fdmgroup.model.User;

@Service
public class WebClientUserService {

	private static final String REST_API_URL = "http://localhost:8088/api/v1/users";
	private final WebClient webClient;
	private ExchangeFilterFunction customResponseFilter =
			ExchangeFilterFunction.ofResponseProcessor(WebClientExceptionFilter::exchangeFilterResponseProcessor);
	
	public WebClientUserService(WebClient.Builder builder) {
		this.webClient = builder
				.baseUrl(REST_API_URL)
				.filter(customResponseFilter)
				.defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
				.build();
	}

	public User getUserByUsername(String username) {
		return webClient
				.get()
				.uri(builder -> builder.path("/username/{username}").build(username))
				.retrieve()
				.bodyToMono(User.class)
				.block();
	}

	public User createUser(User user) {
		return webClient
				.post()
				.bodyValue(user)
				.retrieve()
				.bodyToMono(User.class)
				.block();
	}
	
	
}
