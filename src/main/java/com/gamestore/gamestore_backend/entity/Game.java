package com.gamestore.gamestore_backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "games")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Game title is required")
    @Column(nullable = false, length = 150)
    private String title;

    @NotBlank(message = "Genre is required")
    @Column(nullable = false, length = 50)
    private String genre;

    @NotBlank(message = "ESRB rating is required")
    @Column(name = "esrb_rating", nullable = false, length = 10)
    private String esrbRating;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @NotNull(message = "Stock is required")
    @Min(value = 0, message = "Stock cannot be negative")
    @Column(nullable = false)
    private Integer stock;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "console_id", nullable = false)
    @NotNull(message = "Console is required")
    private Console console;
}