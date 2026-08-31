package com.in28minutes.currencyexchangewebclient.client;

import com.in28minutes.currencyexchangedomain.CurrencyExchange;
import org.springframework.http.HttpMethod;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

public class CurrencyExchangeClient {
    private final RestTemplate restTemplate;
    private  String endpointBaseUrl;

    public CurrencyExchangeClient(String endpointBaseUrl, RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
        this.endpointBaseUrl = endpointBaseUrl;
    }

    public CurrencyExchange retrieveExchange(String from, String to) {
        final UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.fromUriString(endpointBaseUrl+ "/from/{from}/to/{to}");
        return restTemplate.exchange(uriComponentsBuilder.buildAndExpand(from,to).toUri(), HttpMethod.GET, null, CurrencyExchange.class).getBody();
    }
}
