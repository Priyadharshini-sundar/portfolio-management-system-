package com.byld.portfolio.repository;

import com.byld.portfolio.entity.Holding;
import com.byld.portfolio.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface HoldingRepository extends JpaRepository<Holding, UUID> {

    Optional<Holding> findByPortfolioAndSymbol(Portfolio portfolio, String symbol);

    List<Holding> findByPortfolio(Portfolio portfolio);
}