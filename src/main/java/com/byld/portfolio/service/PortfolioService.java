package com.byld.portfolio.service;

import com.byld.portfolio.dto.BuyRequest;
import com.byld.portfolio.dto.CreatePortfolioRequest;
import com.byld.portfolio.dto.HoldingResponse;
import com.byld.portfolio.dto.PortfolioResponse;
import com.byld.portfolio.entity.Holding;
import com.byld.portfolio.entity.Portfolio;
import com.byld.portfolio.entity.Transaction;
import com.byld.portfolio.repository.HoldingRepository;
import com.byld.portfolio.repository.PortfolioRepository;
import com.byld.portfolio.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

import java.util.UUID;
import java.util.List;

import com.byld.portfolio.dto.SellRequest;
import com.byld.portfolio.exception.InsufficientHoldingException;

import com.byld.portfolio.dto.CreateSipRequest;
import com.byld.portfolio.dto.SipResponse;
import com.byld.portfolio.entity.Sip;
import com.byld.portfolio.repository.SipRepository;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class PortfolioService {

    private final PortfolioRepository portfolioRepository;
    private final HoldingRepository holdingRepository;
    private final TransactionRepository transactionRepository;

    private final SipRepository sipRepository;
    private final PriceService priceService;

    public PortfolioResponse createPortfolio(CreatePortfolioRequest request) {
        Portfolio portfolio = Portfolio.builder()
                .id(UUID.randomUUID())
                .clientName(request.clientName())
                .riskProfile(request.riskProfile())
                .cashBalance(BigDecimal.ZERO)
                .build();

        Portfolio saved = portfolioRepository.save(portfolio);
        return mapToResponse(saved);
    }

    public PortfolioResponse getPortfolioById(UUID id) {
        Portfolio portfolio = portfolioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Portfolio not found"));

        return mapToResponse(portfolio);
    }

    public HoldingResponse buy(UUID portfolioId, BuyRequest request) {
        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                .orElseThrow(() -> new RuntimeException("Portfolio not found"));

        String symbol = request.symbol().toUpperCase();

        Holding holding = holdingRepository
                .findByPortfolioAndSymbol(portfolio, symbol)
                .orElse(null);

        if (holding == null) {
            holding = Holding.builder()
                    .id(UUID.randomUUID())
                    .portfolio(portfolio)
                    .symbol(symbol)
                    .quantity(request.quantity())
                    .avgCost(request.price())
                    .build();
        } else {
            BigDecimal oldValue = holding.getQuantity().multiply(holding.getAvgCost());
            BigDecimal newValue = request.quantity().multiply(request.price());
            BigDecimal totalQuantity = holding.getQuantity().add(request.quantity());

            BigDecimal newAvgCost = oldValue.add(newValue)
                    .divide(totalQuantity, 4, RoundingMode.HALF_UP);

            holding.setQuantity(totalQuantity);
            holding.setAvgCost(newAvgCost);
        }

        Holding savedHolding = holdingRepository.save(holding);

        Transaction transaction = Transaction.builder()
                .id(UUID.randomUUID())
                .portfolio(portfolio)
                .symbol(symbol)
                .type("BUY")
                .quantity(request.quantity())
                .price(request.price())
                .createdAt(LocalDateTime.now())
                .build();

        transactionRepository.save(transaction);

        return new HoldingResponse(
                savedHolding.getId(),
                savedHolding.getSymbol(),
                savedHolding.getQuantity(),
                savedHolding.getAvgCost()
        );
    }

    private PortfolioResponse mapToResponse(Portfolio portfolio) {
        return new PortfolioResponse(
                portfolio.getId(),
                portfolio.getClientName(),
                portfolio.getRiskProfile(),
                portfolio.getCashBalance()
        );
    }

    public List<HoldingResponse> getHoldings(UUID portfolioId) {

        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                .orElseThrow(() -> new RuntimeException("Portfolio not found"));

        return holdingRepository.findByPortfolio(portfolio)
                .stream()
                .map(h -> new HoldingResponse(
                        h.getId(),
                        h.getSymbol(),
                        h.getQuantity(),
                        h.getAvgCost()
                ))
                .toList();
    }

    public HoldingResponse sell(UUID portfolioId, SellRequest request) {
        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                .orElseThrow(() -> new RuntimeException("Portfolio not found"));

        String symbol = request.symbol().toUpperCase();

        Holding holding = holdingRepository.findByPortfolioAndSymbol(portfolio, symbol)
                .orElseThrow(() -> new RuntimeException("Holding not found"));

        if (holding.getQuantity().compareTo(request.quantity()) < 0) {
            throw new InsufficientHoldingException("Sell quantity exceeds held quantity");
        }

        BigDecimal remainingQuantity = holding.getQuantity().subtract(request.quantity());
        holding.setQuantity(remainingQuantity);

        Holding savedHolding = holdingRepository.save(holding);

        Transaction transaction = Transaction.builder()
                .id(UUID.randomUUID())
                .portfolio(portfolio)
                .symbol(symbol)
                .type("SELL")
                .quantity(request.quantity())
                .price(request.price())
                .createdAt(LocalDateTime.now())
                .build();

        transactionRepository.save(transaction);

        return new HoldingResponse(
                savedHolding.getId(),
                savedHolding.getSymbol(),
                savedHolding.getQuantity(),
                savedHolding.getAvgCost()
        );
    }

    public SipResponse createSip(UUID portfolioId, CreateSipRequest request) {
        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                .orElseThrow(() -> new RuntimeException("Portfolio not found"));

        String cadence = request.cadence().toUpperCase();

        if (!cadence.equals("MONTHLY") && !cadence.equals("WEEKLY")) {
            throw new IllegalArgumentException("Cadence must be MONTHLY or WEEKLY");
        }

        Sip sip = Sip.builder()
                .id(UUID.randomUUID())
                .portfolio(portfolio)
                .symbol(request.symbol().toUpperCase())
                .amount(request.amount())
                .cadence(cadence)
                .startDate(request.startDate())
                .nextRunDate(request.startDate())
                .active(true)
                .build();

        Sip saved = sipRepository.save(sip);
        return mapToSipResponse(saved);
    }

    public void executeDueSips() {
        List<Sip> dueSips = sipRepository.findByActiveTrueAndNextRunDateLessThanEqual(LocalDate.now());

        for (Sip sip : dueSips) {
            BigDecimal currentPrice = priceService.getCurrentPrice(sip.getSymbol());

            BigDecimal quantity = sip.getAmount()
                    .divide(currentPrice, 4, RoundingMode.HALF_UP);

            BuyRequest buyRequest = new BuyRequest(
                    sip.getSymbol(),
                    quantity,
                    currentPrice
            );

            buy(sip.getPortfolio().getId(), buyRequest);

            if (sip.getCadence().equals("MONTHLY")) {
                sip.setNextRunDate(sip.getNextRunDate().plusMonths(1));
            } else {
                sip.setNextRunDate(sip.getNextRunDate().plusWeeks(1));
            }

            sipRepository.save(sip);
        }
    }

    private SipResponse mapToSipResponse(Sip sip) {
        return new SipResponse(
                sip.getId(),
                sip.getSymbol(),
                sip.getAmount(),
                sip.getCadence(),
                sip.getStartDate(),
                sip.getNextRunDate(),
                sip.getActive()
        );
    }
}