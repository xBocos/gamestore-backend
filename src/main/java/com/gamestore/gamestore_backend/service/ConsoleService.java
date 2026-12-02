package com.gamestore.gamestore_backend.service;

import com.gamestore.gamestore_backend.entity.Console;
import com.gamestore.gamestore_backend.repository.ConsoleRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsoleService {

    private final ConsoleRepository consoleRepository;

    public List<Console> findAll() {
        return consoleRepository.findAll();
    }

    public Console findById(Long id) {
        return consoleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Console not found with id: " + id));
    }

    public Console save(Console console) {
        if (console.getId() != null) {
            if (consoleRepository.existsById(console.getId())) {
                throw new DataIntegrityViolationException("Console already exists with id: " + console.getId());
            }
            throw new IllegalArgumentException("Do not provide an ID when creating a new console");
        }
        return consoleRepository.save(console);
    }

    public Console update(Long id, Console updatedConsole) {
        Console existing = findById(id);
        existing.setName(updatedConsole.getName());
        existing.setManufacturer(updatedConsole.getManufacturer());
        existing.setReleaseYear(updatedConsole.getReleaseYear());
        existing.setPrice(updatedConsole.getPrice());
        existing.setStock(updatedConsole.getStock());
        return consoleRepository.save(existing);
    }

    public void delete(Long id) {
        Console existing = findById(id);
        consoleRepository.delete(existing);
    }
}