package com.indivaragroup.currency.conversion.service.converter;

import com.indivaragroup.currency.conversion.service.config.RateProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class CurrencyConverter {

    private final RateProperties rateProperties;

    public BigDecimal getRate(String from, String to) {
        double rate = rateProperties.rates()
                .stream()
                .filter(r -> r.from().equalsIgnoreCase(from))
                .filter(r -> r.to().equalsIgnoreCase(to))
                .findFirst()
                .map(RateProperties.RateEntry::rate)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No rate found for " + from + " -> " + to));
        return BigDecimal.valueOf(rate);
    }

    public BigDecimal convert(BigDecimal amount, String from, String to) {
        return amount.multiply(getRate(from, to));
    }

}
