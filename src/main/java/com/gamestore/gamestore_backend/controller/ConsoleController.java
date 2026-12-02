package com.gamestore.gamestore_backend.controller;

import com.gamestore.gamestore_backend.entity.Console;
import com.gamestore.gamestore_backend.service.ConsoleService;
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
@RequestMapping("/api/consoles")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Consoles", description = "CRUD operations for gaming consoles")
public class ConsoleController {

    private final ConsoleService consoleService;

    @Operation(summary = "List all consoles")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Consoles retrieved"),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "403", description = "Forbidden")
    })
    @GetMapping
    public ResponseEntity<List<Console>> getAll() {
        return ResponseEntity.ok(consoleService.findAll());
    }

    @Operation(summary = "Get console by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Console found"),
            @ApiResponse(responseCode = "403", description = "Forbidden"),
            @ApiResponse(responseCode = "404", description = "Console not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Console> getById(@Parameter(description = "Console ID", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(consoleService.findById(id));
    }

    @Operation(summary = "Create a new console")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Console created"),
            @ApiResponse(responseCode = "400", description = "Validation error"),
            @ApiResponse(responseCode = "403", description = "Forbidden"),
            @ApiResponse(responseCode = "409", description = "Console ID already exists")
    })
    @PostMapping
    public ResponseEntity<Console> create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @Content(examples = @ExampleObject(value = "{\"name\": \"PlayStation 5\", \"manufacturer\": \"Sony\", \"releaseYear\": 2020, \"price\": 499.99, \"stock\": 10}"))
            )
            @Valid @RequestBody Console console) {
        return ResponseEntity.status(HttpStatus.CREATED).body(consoleService.save(console));
    }

    @Operation(summary = "Update an existing console")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Console updated"),
            @ApiResponse(responseCode = "403", description = "Forbidden"),
            @ApiResponse(responseCode = "404", description = "Console not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Console> update(
            @Parameter(description = "Console ID", example = "1") @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @Content(examples = @ExampleObject(value = "{\"name\": \"PlayStation 5 Pro\", \"manufacturer\": \"Sony\", \"releaseYear\": 2024, \"price\": 699.99, \"stock\": 8}"))
            )
            @Valid @RequestBody Console console) {
        return ResponseEntity.ok(consoleService.update(id, console));
    }

    @Operation(summary = "Delete a console by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Console deleted"),
            @ApiResponse(responseCode = "403", description = "Forbidden"),
            @ApiResponse(responseCode = "404", description = "Console not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@Parameter(description = "Console ID", example = "1") @PathVariable Long id) {
        consoleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}