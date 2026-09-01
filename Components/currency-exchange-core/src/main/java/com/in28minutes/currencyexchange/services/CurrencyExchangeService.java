package com.in28minutes.currencyexchange.services;

import com.in28minutes.currencyexchange.db.repository.CurrencyExchangeRepository;
import com.in28minutes.currencyexchange.domain.CurrencyExchange;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

@Service
public class CurrencyExchangeService {
    private final CurrencyExchangeRepository currencyExchangeRepository;
    private final Environment environment;


    public CurrencyExchangeService(CurrencyExchangeRepository currencyExchangeRepository, Environment environment) {
        this.currencyExchangeRepository = currencyExchangeRepository;
        this.environment = environment;
    }

    public CurrencyExchange retrieveExchange(String from, String to) {
        CurrencyExchange currencyExchange = currencyExchangeRepository.findByFromAndTo(from, to);
        if(currencyExchange == null) {
            throw new RuntimeException("Unable to find data for "+ from + "to" + to);
        }
        currencyExchange.setEnvironment(environment.getProperty("local.server.port"));
        return currencyExchange;
    }
}