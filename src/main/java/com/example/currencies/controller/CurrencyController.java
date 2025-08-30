package com.example.currencies.controller;

import com.example.currencies.dto.ExchangeRatesResponse;
import com.example.currencies.service.CurrencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/currencies")
@RequiredArgsConstructor
public class CurrencyController {

    private final CurrencyService currencyService;

    @GetMapping
    public ResponseEntity<?> getExchangeRates() {
        try {
            if (Math.random() > 0.5) {
                throw new RuntimeException("Random failure as per requirements");
            }
            return ResponseEntity.ok(currencyService.getExchangeRates());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "error", "Failed to get exchange rates",
                            "message", e.getMessage()
                    ));
        }
    }
}
