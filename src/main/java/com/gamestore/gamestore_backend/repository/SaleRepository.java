package com.gamestore.gamestore_backend.repository;

import com.gamestore.gamestore_backend.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepository extends JpaRepository<Sale, Long> {
}