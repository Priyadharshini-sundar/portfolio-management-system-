package com.byld.portfolio.controller;

import com.byld.portfolio.dto.CreatePortfolioRequest;
import com.byld.portfolio.dto.PortfolioResponse;
import com.byld.portfolio.service.PortfolioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.byld.portfolio.dto.BuyRequest;
import com.byld.portfolio.dto.HoldingResponse;

import java.util.List;
import java.util.UUID;

import com.byld.portfolio.dto.SellRequest;

import com.byld.portfolio.dto.CreateSipRequest;
import com.byld.portfolio.dto.SipResponse;

@RestController
@RequestMapping("/v1/portfolios")
@RequiredArgsConstructor
public class PortfolioController {

    private final PortfolioService portfolioService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PortfolioResponse createPortfolio(
            @Valid @RequestBody CreatePortfolioRequest request
    ) {
        return portfolioService.createPortfolio(request);
    }

    @GetMapping("/{id}")
    public PortfolioResponse getPortfolio(@PathVariable UUID id) {
        return portfolioService.getPortfolioById(id);
    }

    @PostMapping("/{id}/transactions/buy")
    public HoldingResponse buy(
            @PathVariable UUID id,
            @Valid @RequestBody BuyRequest request
    ) {
        return portfolioService.buy(id, request);
    }

    @GetMapping("/{id}/holdings")
    public List<HoldingResponse> getHoldings(@PathVariable UUID id) {
        return portfolioService.getHoldings(id);
    }

    @PostMapping("/{id}/transactions/sell")
    public HoldingResponse sell(
            @PathVariable UUID id,
            @Valid @RequestBody SellRequest request
    ) {
        return portfolioService.sell(id, request);
    }

    @PostMapping("/{id}/sips")
    @ResponseStatus(HttpStatus.CREATED)
    public SipResponse createSip(
            @PathVariable UUID id,
            @Valid @RequestBody CreateSipRequest request
    ) {
        return portfolioService.createSip(id, request);
    }
}