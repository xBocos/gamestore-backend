package com.gamestore.gamestore_backend.controller;

import com.gamestore.gamestore_backend.entity.Sale;
import com.gamestore.gamestore_backend.service.SaleService;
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
@RequestMapping("/api/sales")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Sales", description = "Transactional master-detail sales management")
public class SaleController {

    private final SaleService saleService;

    @Operation(summary = "List all sales")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Sales retrieved"),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "403", description = "Forbidden")
    })
    @GetMapping
    public ResponseEntity<List<Sale>> getAll() {
        return ResponseEntity.ok(saleService.findAll());
    }

    @Operation(summary = "Get sale by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Sale found"),
            @ApiResponse(responseCode = "403", description = "Forbidden"),
            @ApiResponse(responseCode = "404", description = "Sale not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Sale> getById(@Parameter(description = "Sale ID", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(saleService.findById(id));
    }

    @Operation(summary = "Register a new transactional sale", description = "Validates stock, deducts sold quantities, and persists Master-Detail via Cascade")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Sale registered and stock updated"),
            @ApiResponse(responseCode = "400", description = "Insufficient stock or invalid data"),
            @ApiResponse(responseCode = "403", description = "Forbidden"),
            @ApiResponse(responseCode = "404", description = "Game not found"),
            @ApiResponse(responseCode = "409", description = "Sale ID already exists")
    })
    @PostMapping
    public ResponseEntity<Sale> create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @Content(examples = @ExampleObject(value = "{\"customerName\": \"Leonardo Bocos\", \"details\": [{\"game\": {\"id\": 1}, \"quantity\": 2}]}"))
            )
            @Valid @RequestBody Sale sale) {
        return ResponseEntity.status(HttpStatus.CREATED).body(saleService.createSale(sale));
    }
}