package com.byld.portfolio.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "portfolios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Portfolio {

    @Id
    private UUID id;

    @Column(name = "client_name", nullable = false)
    private String clientName;

    @Column(name = "risk_profile", nullable = false)
    private String riskProfile;

    @Column(name = "cash_balance", nullable = false)
    private BigDecimal cashBalance;
}