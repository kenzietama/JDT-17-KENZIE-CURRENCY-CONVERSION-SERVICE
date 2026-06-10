package com.indivaragroup.currency.conversion.service.service;

import com.indivaragroup.currency.conversion.service.converter.CurrencyConverter;
import com.indivaragroup.currency.conversion.service.dto.ConversionRequest;
import com.indivaragroup.currency.conversion.service.dto.ConversionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ConverterService {

    private final CurrencyConverter currencyConverter;

    public ConversionResponse convert(ConversionRequest request) {
        BigDecimal rate = currencyConverter.getRate(request.getFrom(), request.getTo());
        BigDecimal result = currencyConverter.convert(request.getAmount(), request.getFrom(), request.getTo());

        return ConversionResponse.builder()
                .amount(request.getAmount())
                .from(request.getFrom())
                .to(request.getTo())
                .rate(rate)
                .result(result)
                .build();
    }

}
