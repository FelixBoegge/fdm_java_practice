package com.fdmgroup.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.fdmgroup.model.Book;
import com.fdmgroup.service.FeignClientBookService;


@Controller
public class BookController {
	
	private final FeignClientBookService service;
	
	public BookController(FeignClientBookService service) {
		this.service = service;
	}

	@GetMapping("")
	public String goToIndex() {
		return "index";
	}
	
	@RequestMapping("allBooks")
	public String getAllBooks(Model model) {
		model.addAttribute("allBooks", service.getAllBooks());
		return "all-books";
	}
	
	@RequestMapping("addBook")
	public String addBook(Model model) {
		model.addAttribute("book", new Book());
		return "add-book";
	}
	
	@PostMapping("addBookSubmit")
	public String addBookSubmit(Model model, @ModelAttribute Book book) {
		service.createBook(book);
		return getAllBooks(model);
	}
	
	@GetMapping("editBook")
	public String editBook(@RequestParam int id, Model model) {
		model.addAttribute("book", service.getBookById(id));
		return "edit-book";
	}
	
	@PostMapping("editBookSubmit")
	public String editBookSubmit(@ModelAttribute Book book) {
		service.updateBook(book.getId(), book);
		return "forward:/allBooks";
	}
	
	@GetMapping("deleteBook")
	public String deleteBook(@RequestParam int id) {
		service.deleteBook(id);
		return "forward:/allBooks";
	}
	
}
