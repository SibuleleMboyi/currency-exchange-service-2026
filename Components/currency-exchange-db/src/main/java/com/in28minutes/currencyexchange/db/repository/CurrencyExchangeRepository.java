package com.in28minutes.currencyexchange.db.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.in28minutes.currencyexchange.domain.CurrencyExchange;

public interface CurrencyExchangeRepository extends JpaRepository<CurrencyExchange, Long> {
    CurrencyExchange findByFromAndTo(String from, String to);
}