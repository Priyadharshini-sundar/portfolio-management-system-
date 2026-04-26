package com.byld.portfolio.repository;

import com.byld.portfolio.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface PortfolioRepository extends JpaRepository<Portfolio, UUID> {
}