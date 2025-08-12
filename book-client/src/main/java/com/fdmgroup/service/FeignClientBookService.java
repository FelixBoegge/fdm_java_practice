package com.fdmgroup.service;

import java.util.List;

import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.fdmgroup.config.FeignClientCustomConfig;
import com.fdmgroup.model.Book;

@FeignClient(name="BOOK-API", path="/api/v1/books")
@LoadBalancerClient(value="BOOK-API", configuration=FeignClientCustomConfig.class)
public interface FeignClientBookService extends RESTBookService {

	@Override
	@GetMapping
	public List<Book> getAllBooks();
	
	@Override
	@GetMapping("/{id}")
	public Book getBookById(@PathVariable(value = "id") int id);

	@Override
	@PostMapping
	public Book createBook(@RequestBody Book book);

	@Override
	@PutMapping("/{id}")
	public Book updateBook(@PathVariable(value = "id") int id, @RequestBody Book book);

	@Override
	@DeleteMapping("/{id}")
	public void deleteBook(@PathVariable(value = "id") int id);
}
