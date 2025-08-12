package com.fdmgroup.springdata.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fdmgroup.springdata.model.Game;
import com.fdmgroup.springdata.repository.GameRepository;

@Service
public class GameService {
	private final static Logger log = LoggerFactory.getLogger(GameService.class);
    private GameRepository gameRepo;

    @Autowired
    public GameService(GameRepository gameRepo) {
        this.gameRepo = gameRepo;
    }

    public Game addGame(Game game) {
        if(game.getPrice()>= 0 && !gameRepo.existsById(game.getId())) {
        	log.info("Game added succesfully.");
            return gameRepo.save(game);
        }
        log.warn("Game not persisted.");
        return null;
    }

    public Game getGame(int id) {
        Optional<Game> optGame = gameRepo.findById(id);
        if(optGame.isPresent()) {
            return optGame.get();
        }
        return null;
    }

    public Game updateGame(Game game) {
        if(gameRepo.existsById(game.getId()) && game.getPrice() >= 0) {
            gameRepo.save(game);
            return game;
        } 
        return null;
    }

    public void deleteGame(int id) {
        gameRepo.deleteById(id);
    }

    public List<Game> listAll() {
        return gameRepo.findAll();
    }
    
    public Game findByName(String name) {
    	Optional<Game> optGame = gameRepo.findByName(name);
    	if (optGame.isPresent()) {
    		return optGame.get();
    	}
    	return null;
    }
    
    public List<Game> findByPublisher(String publisher) {
    	return gameRepo.findByPublisherContainsIgnoreCase(publisher);
    }
    
    public List<Game> listByPriceLessThan(double price) {
    	return gameRepo.listAllByPriceLessThan(price);
    }
    
}
