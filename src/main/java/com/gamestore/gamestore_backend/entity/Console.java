package com.gamestore.gamestore_backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "consoles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Console {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Console name is required")
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Manufacturer is required")
    @Column(nullable = false, length = 60)
    private String manufacturer;

    @NotNull(message = "Release year is required")
    @Min(value = 1970, message = "Release year must be valid")
    @Column(name = "release_year", nullable = false)
    private Integer releaseYear;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @NotNull(message = "Stock is required")
    @Min(value = 0, message = "Stock cannot be negative")
    @Column(nullable = false)
    private Integer stock;
}