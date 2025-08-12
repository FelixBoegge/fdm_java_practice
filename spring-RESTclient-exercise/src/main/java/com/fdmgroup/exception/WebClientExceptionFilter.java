package com.fdmgroup.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.reactive.function.client.ClientResponse;

import reactor.core.publisher.Mono;

public class WebClientExceptionFilter {
	
	private WebClientExceptionFilter() {}
	
	public static Mono<ClientResponse> exchangeFilterResponseProcessor(ClientResponse response) {
		HttpStatusCode status = response.statusCode();
		
		if (status.equals(HttpStatus.NOT_FOUND) || status.equals(HttpStatus.CONFLICT)) {
			return response.bodyToMono(String.class)
					.flatMap(body -> Mono.error(new UserException(body, status.toString())));
		}
		
		if (status.equals(HttpStatus.BAD_REQUEST)) {
			return response.bodyToMono(String.class)
					.flatMap(body -> Mono.error(new InvalidUserException(body)));
		}
		
		return Mono.just(response);
	}

}
