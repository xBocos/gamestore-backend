package com.gamestore.gamestore_backend.controller;

import com.gamestore.gamestore_backend.entity.Game;
import com.gamestore.gamestore_backend.service.GameService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Games", description = "CRUD operations for video games catalog")
public class GameController {

    private final GameService gameService;

    @Operation(summary = "List all games")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Games retrieved"),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "403", description = "Forbidden")
    })
    @GetMapping
    public ResponseEntity<List<Game>> getAll() {
        return ResponseEntity.ok(gameService.findAll());
    }

    @Operation(summary = "Get game by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Game found"),
            @ApiResponse(responseCode = "403", description = "Forbidden"),
            @ApiResponse(responseCode = "404", description = "Game not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Game> getById(@Parameter(description = "Game ID", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(gameService.findById(id));
    }

    @Operation(summary = "Create a new game")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Game created"),
            @ApiResponse(responseCode = "400", description = "Validation error"),
            @ApiResponse(responseCode = "403", description = "Forbidden"),
            @ApiResponse(responseCode = "409", description = "Game ID already exists")
    })
    @PostMapping
    public ResponseEntity<Game> create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @Content(examples = @ExampleObject(value = "{\"title\": \"God of War Ragnarok\", \"genre\": \"Action\", \"esrbRating\": \"M\", \"price\": 69.99, \"stock\": 15, \"console\": {\"id\": 1}}"))
            )
            @Valid @RequestBody Game game) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gameService.save(game));
    }

    @Operation(summary = "Update an existing game")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Game updated"),
            @ApiResponse(responseCode = "403", description = "Forbidden"),
            @ApiResponse(responseCode = "404", description = "Game not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Game> update(
            @Parameter(description = "Game ID", example = "1") @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @Content(examples = @ExampleObject(value = "{\"title\": \"God of War Ragnarok\", \"genre\": \"Action-Adventure\", \"esrbRating\": \"M\", \"price\": 59.99, \"stock\": 20, \"console\": {\"id\": 1}}"))
            )
            @Valid @RequestBody Game game) {
        return ResponseEntity.ok(gameService.update(id, game));
    }

    @Operation(summary = "Delete a game by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Game deleted"),
            @ApiResponse(responseCode = "403", description = "Forbidden"),
            @ApiResponse(responseCode = "404", description = "Game not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@Parameter(description = "Game ID", example = "1") @PathVariable Long id) {
        gameService.delete(id);
        return ResponseEntity.noContent().build();
    }
}