package com.gamestore.gamestore_backend.repository;

import com.gamestore.gamestore_backend.entity.Console;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsoleRepository extends JpaRepository<Console, Long> {
}