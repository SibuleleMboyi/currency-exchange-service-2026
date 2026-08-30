package com.in28minutes.currencyexchangedb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.in28minutes.currencyexchangedomain.CurrencyExchange;

public interface CurrencyExchangeRepository extends JpaRepository<CurrencyExchange, Long> {
    CurrencyExchange findByFromAndTo(String from, String to);
}