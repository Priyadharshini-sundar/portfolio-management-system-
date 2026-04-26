package com.byld.portfolio.scheduler;

import com.byld.portfolio.service.PortfolioService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SipScheduler {

    private final PortfolioService portfolioService;

    @Scheduled(fixedRate = 60000)
    public void runSips() {
        portfolioService.executeDueSips();
    }
}