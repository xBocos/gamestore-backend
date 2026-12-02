package com.gamestore.gamestore_backend.service;

import com.gamestore.gamestore_backend.entity.Game;
import com.gamestore.gamestore_backend.entity.Sale;
import com.gamestore.gamestore_backend.entity.SaleDetail;
import com.gamestore.gamestore_backend.repository.GameRepository;
import com.gamestore.gamestore_backend.repository.SaleRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SaleService {

    private final SaleRepository saleRepository;
    private final GameRepository gameRepository;

    public List<Sale> findAll() {
        return saleRepository.findAll();
    }

    public Sale findById(Long id) {
        return saleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sale not found with id: " + id));
    }

    @Transactional
    public Sale createSale(Sale sale) {
        if (sale.getId() != null) {
            if (saleRepository.existsById(sale.getId())) {
                throw new DataIntegrityViolationException("Sale already exists with id: " + sale.getId());
            }
            throw new IllegalArgumentException("Do not provide an ID when creating a new sale");
        }

        sale.setSaleDate(LocalDateTime.now());
        BigDecimal total = BigDecimal.ZERO;

        for (SaleDetail detail : sale.getDetails()) {
            Long gameId = detail.getGame().getId();
            Game game = gameRepository.findById(gameId)
                    .orElseThrow(() -> new EntityNotFoundException("Game not found with id: " + gameId));

            if (game.getStock() < detail.getQuantity()) {
                throw new IllegalArgumentException("Insufficient stock for game: " + game.getTitle()
                        + " (Available: " + game.getStock() + ")");
            }

            game.setStock(game.getStock() - detail.getQuantity());
            gameRepository.save(game);

            detail.setSale(sale);
            detail.setGame(game);
            detail.setUnitPrice(game.getPrice());

            BigDecimal subtotal = game.getPrice().multiply(BigDecimal.valueOf(detail.getQuantity()));
            detail.setSubtotal(subtotal);
            total = total.add(subtotal);
        }

        sale.setTotal(total);
        return saleRepository.save(sale);
    }
}