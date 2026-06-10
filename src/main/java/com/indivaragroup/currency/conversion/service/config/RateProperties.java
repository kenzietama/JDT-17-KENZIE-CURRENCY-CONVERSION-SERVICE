package com.indivaragroup.currency.conversion.service.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Validated
@ConfigurationProperties("conversion-rate")
public record RateProperties(
        List<RateEntry> rates
) {
    public record RateEntry(
            String from,
            String to, 
            double rate
    ) {
    }
}
