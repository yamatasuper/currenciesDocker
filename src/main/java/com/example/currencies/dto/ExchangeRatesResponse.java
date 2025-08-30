package com.example.currencies.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExchangeRatesResponse {
    @JsonProperty("exchangeRateCNY")
    private double cnyRate;

    @JsonProperty("exchangeRateUSD")
    private double usdRate;

    @JsonProperty("exchangeRateEUR")
    private double eurRate;
}