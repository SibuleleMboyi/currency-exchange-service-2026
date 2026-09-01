package com.in28minutes.currencyexchangeweb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
        "com.in28minutes.currencyexchangeweb",
        "com.in28minutes.currencyexchangecore",
        "com.in28minutes.currencyexchangedb",
        "com.in28minutes.currencyexchangedomain"})
@EnableJpaRepositories(basePackages = "com.in28minutes.currencyexchangedb.repository")
@EntityScan(basePackages = "com.in28minutes.currencyexchangedomain")
public class CurrencyExchangeServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CurrencyExchangeServiceApplication.class, args);
    }

}
