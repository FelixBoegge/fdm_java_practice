package com.fdmgroup.springweb.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.fdmgroup.springweb.model.Game;

@Repository
public class GameRepository {
    //Fake Repository class - all game objects are store in this map
    //and not in an actual database.
    private Map<Integer, Game> games = new HashMap<>();

    public Game save(Game game) {
        games.put(game.getId(), game);
        return games.get(game.getId());
    }

    public Optional<Game> findById(int id) {
        if(games.containsKey(id)) {
            return Optional.ofNullable(games.get(id));
        }
        return Optional.empty();
    }

    public void deleteById(int id) {
        games.remove(id);
    }

    public List<Game> findAll() {
        return new ArrayList<>(games.values());
    }

    public boolean existsById(int id) {
        return games.containsKey(id);
    }
}
