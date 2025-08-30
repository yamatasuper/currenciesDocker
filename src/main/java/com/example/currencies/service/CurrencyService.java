package com.example.currencies.service;

import com.example.currencies.dto.ExchangeRatesResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;

@Service
@Slf4j
public class CurrencyService {

    @Value("classpath:exchange-rate.json")
    private Resource resourceFile;

    public ExchangeRatesResponse getExchangeRates() throws IOException {
        log.info("Reading exchange rates from file: {}", resourceFile.getURI());
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream is = resourceFile.getInputStream()) {
            return mapper.readValue(is, ExchangeRatesResponse.class);
        } catch (IOException e) {
            log.error("Failed to read exchange rates", e);
            throw e;
        }
    }
}