package com.gamestore.gamestore_backend.service;

import com.gamestore.gamestore_backend.entity.Console;
import com.gamestore.gamestore_backend.entity.Game;
import com.gamestore.gamestore_backend.repository.ConsoleRepository;
import com.gamestore.gamestore_backend.repository.GameRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GameService {

    private final GameRepository gameRepository;
    private final ConsoleRepository consoleRepository;

    public List<Game> findAll() {
        return gameRepository.findAll();
    }

    public Game findById(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Game not found with id: " + id));
    }

    public Game save(Game game) {
        if (game.getId() != null) {
            if (gameRepository.existsById(game.getId())) {
                throw new DataIntegrityViolationException("Game already exists with id: " + game.getId());
            }
            throw new IllegalArgumentException("Do not provide an ID when creating a new game");
        }

        Long consoleId = game.getConsole().getId();
        Console console = consoleRepository.findById(consoleId)
                .orElseThrow(() -> new EntityNotFoundException("Console not found with id: " + consoleId));
        game.setConsole(console);
        return gameRepository.save(game);
    }

    public Game update(Long id, Game updatedGame) {
        Game existing = findById(id);
        Long consoleId = updatedGame.getConsole().getId();
        Console console = consoleRepository.findById(consoleId)
                .orElseThrow(() -> new EntityNotFoundException("Console not found with id: " + consoleId));

        existing.setTitle(updatedGame.getTitle());
        existing.setGenre(updatedGame.getGenre());
        existing.setEsrbRating(updatedGame.getEsrbRating());
        existing.setPrice(updatedGame.getPrice());
        existing.setStock(updatedGame.getStock());
        existing.setConsole(console);
        return gameRepository.save(existing);
    }

    public void delete(Long id) {
        Game existing = findById(id);
        gameRepository.delete(existing);
    }
}