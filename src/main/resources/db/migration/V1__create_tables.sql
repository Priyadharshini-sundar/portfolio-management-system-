CREATE TABLE portfolios (
                            id UUID PRIMARY KEY,
                            client_name VARCHAR(100) NOT NULL,
                            risk_profile VARCHAR(50) NOT NULL,
                            cash_balance NUMERIC(19,4) NOT NULL DEFAULT 0
);

CREATE TABLE holdings (
                          id UUID PRIMARY KEY,
                          portfolio_id UUID NOT NULL,
                          symbol VARCHAR(20) NOT NULL,
                          quantity NUMERIC(19,4) NOT NULL,
                          avg_cost NUMERIC(19,4) NOT NULL,
                          CONSTRAINT fk_holdings_portfolio
                              FOREIGN KEY (portfolio_id)
                                  REFERENCES portfolios(id)
);

CREATE TABLE transactions (
                              id UUID PRIMARY KEY,
                              portfolio_id UUID NOT NULL,
                              symbol VARCHAR(20) NOT NULL,
                              type VARCHAR(10) NOT NULL,
                              quantity NUMERIC(19,4) NOT NULL,
                              price NUMERIC(19,4) NOT NULL,
                              created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                              CONSTRAINT fk_transactions_portfolio
                                  FOREIGN KEY (portfolio_id)
                                      REFERENCES portfolios(id)
);

CREATE TABLE sips (
                      id UUID PRIMARY KEY,
                      portfolio_id UUID NOT NULL,
                      symbol VARCHAR(20) NOT NULL,
                      amount NUMERIC(19,4) NOT NULL,
                      cadence VARCHAR(20) NOT NULL,
                      start_date DATE NOT NULL,
                      next_run_date DATE NOT NULL,
                      active BOOLEAN NOT NULL DEFAULT TRUE,
                      CONSTRAINT fk_sips_portfolio
                          FOREIGN KEY (portfolio_id)
                              REFERENCES portfolios(id)
);