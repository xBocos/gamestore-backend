package com.gamestore.gamestore_backend.controller;

import com.gamestore.gamestore_backend.entity.Console;
import com.gamestore.gamestore_backend.service.ConsoleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consoles")
@RequiredArgsConstructor
public class ConsoleController {

    private final ConsoleService consoleService;

    @GetMapping
    public ResponseEntity<List<Console>> getAll() {
        return ResponseEntity.ok(consoleService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Console> getById(@PathVariable Long id) {
        return ResponseEntity.ok(consoleService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Console> create(@Valid @RequestBody Console console) {
        return ResponseEntity.status(HttpStatus.CREATED).body(consoleService.save(console));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Console> update(@PathVariable Long id, @Valid @RequestBody Console console) {
        return ResponseEntity.ok(consoleService.update(id, console));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        consoleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}