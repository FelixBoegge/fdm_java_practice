package com.fdmgroup.springdata.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fdmgroup.springdata.model.Game;
import com.fdmgroup.springdata.service.GameService;

@Controller
public class GameController {
	private final static Logger log = LoggerFactory.getLogger(GameController.class);
	private GameService gameService;
	
	@Autowired
	public GameController(GameService gameService) {
		super();
		this.gameService = gameService;
	}

	/*
	 * Model -> Container to pass objects to HTML page
	 */
	@GetMapping("/add-game")
	public String displayAddGame(Model model, @ModelAttribute Game game) {
		model.addAttribute("game", new Game());
		
		if (game != null) {
			model.addAttribute("game", game);
		}
		return "addGame";
	}
	
	@GetMapping("/show-games")
	public String displayShowGames(Model model) {
		log.info("Displaying all games");
		model.addAttribute("games", gameService.listAll());
		return "showGames";
	}
	
	/*
	 * ModelAttribute - Receives the game sent through the form.
	 */
	@PostMapping("/submit-new-game")
	public String handleSubmitNewGame(@ModelAttribute Game game, RedirectAttributes redirectAttributes) {
		log.info("Adding game: " + game);
		if (gameService.addGame(game) == null) {
			redirectAttributes.addFlashAttribute("errorMessege", "Unable to add game, please check that the game has a positive price and that the ID is unique.");
			redirectAttributes.addFlashAttribute("game", game);
			return "redirect:/add-game";
		}
		return "redirect:/show-games";
	}
	
	@GetMapping("/delete-game")
	public String handleDeleteGame(@RequestParam("id") int id) {
		gameService.deleteGame(id);
		return "redirect:/show-games";
	}
	
	@GetMapping("/edit-game")
	public String displayEditGame(Model model, @RequestParam("id") int id) {
		model.addAttribute("game", gameService.getGame(id));
		return "editGame";
	}
	
	@PostMapping("/submit-edit-game")
	public String handleSubmitEditGame(@ModelAttribute Game game, RedirectAttributes redirectAttributes) {
		log.info("Editting game: " + game);
		if (gameService.updateGame(game) == null) {
			redirectAttributes.addFlashAttribute("errorMessege", "Unable to edit game, please check that the game has a positive price.");
			redirectAttributes.addFlashAttribute("game", game);
			redirectAttributes.addAttribute("id", game.getId());
			return "redirect:/edit-game";
		}
		return "redirect:/show-games";
	}
	
	@GetMapping("/game-details")
	public String displayGameDetails(Model model, @RequestParam("id") int id) {
		model.addAttribute("game", gameService.getGame(id));
		return "gameDetails";
	}
	
	@PostMapping("search-by-publisher")
	public String handleSearchByPublisher(Model model, @RequestParam("publisher") String publisher) {
		if (gameService.findByPublisher(publisher).isEmpty()) {
			log.warn("Games not found for publisher: " + publisher);
			return "errorPage";
		}
		model.addAttribute("games", gameService.findByPublisher(publisher));
		return "showGames";
	}
	
	@PostMapping("search-by-name")
	public String handleSearchByName(Model model, @RequestParam("name") String name) {
		if (gameService.findByName(name) != null) {
			log.info("Game found for name: " + name);
			model.addAttribute("game", gameService.findByName(name));
			return "gameDetails";
		}
		log.warn("Game not found for name: " + name);
		return "errorPage";
	}
	
	@PostMapping("search-by-price-less-than")
	public String handleSearchByPriceLessThan(Model model, @RequestParam("price") double price) {
		if (gameService.listByPriceLessThan(price).isEmpty()) {
			log.warn("Games not found for price lower than: " + price);
			return "errorPage";
		}
		model.addAttribute("games", gameService.listByPriceLessThan(price));
		return "showGames";
	}
	
}
