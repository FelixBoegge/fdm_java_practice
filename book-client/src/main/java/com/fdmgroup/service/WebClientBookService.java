package com.fdmgroup.service;

import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;

import com.fdmgroup.exception.WebClientExceptionFilter;
import com.fdmgroup.model.Book;

@Service
public class WebClientBookService implements RESTBookService {
	
	private static final String REST_API_URL = "http://BOOK-API/api/v1/books";
	private final WebClient webClient;
	private ExchangeFilterFunction customResponseFilter =
			ExchangeFilterFunction.ofResponseProcessor(WebClientExceptionFilter::exchangeFilterResponseProcessor);
	
	public WebClientBookService(WebClient.Builder builder) {
		this.webClient= builder
				.baseUrl(REST_API_URL)
				.filter(customResponseFilter)
				.defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
				.build();
	}

	@Override
	public List<Book> getAllBooks() {
		return webClient.get()		// everything before retrieve() sets up our request
				.retrieve()			// everything after retrieve() defines how we want to process the response
				.bodyToFlux(Book.class)
//				.filter(book -> book.getTitle().isEmpty())
				.collectList()
				.block();		
	}

	@Override
	public Book createBook(Book book) {
		return webClient.post()
				.bodyValue(book)
				.retrieve()
				.bodyToMono(Book.class) // 0 or 1
				.block();
	}

	@Override
	public Book getBookById(int id) {
		return webClient.get()
				.uri(builder -> builder.path("/{id}").build(id))
				.retrieve()
				.bodyToMono(Book.class)
				.block();
	}

	@Override
	public Book updateBook(int id, Book book) {
		return webClient.put()
				.uri(builder -> builder.path("/{id}").build(id))
				.bodyValue(book)
				.retrieve()
				.bodyToMono(Book.class)
				.block();
	}
	
	@Override
	public void deleteBook(int id) {
		webClient.delete()
				.uri(builder -> builder.path("/{id}").build(id))
				.retrieve()
				.toBodilessEntity()
				.block();
	}

}
