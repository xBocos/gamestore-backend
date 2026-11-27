package com.gamestore.gamestore_backend.repository;

import com.gamestore.gamestore_backend.entity.Game;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long> {
}