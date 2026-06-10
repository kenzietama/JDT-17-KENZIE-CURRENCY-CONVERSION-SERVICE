package com.indivaragroup.currency.conversion.service.controller;

import com.indivaragroup.currency.conversion.service.config.RateProperties;
import com.indivaragroup.currency.conversion.service.dto.ConversionRequest;
import com.indivaragroup.currency.conversion.service.dto.ConversionResponse;
import com.indivaragroup.currency.conversion.service.service.ConverterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ConverterController {

    private final ConverterService converterService;
    private final RateProperties rateProperties;

    @Value("${APP_NAME:Unknown Application}")
    private String appName;

    @Value("${app.message:No profile active}")
    private String profileMessage;

    @GetMapping("/converter")
    public ResponseEntity<ConversionResponse> convert(@Valid @ModelAttribute ConversionRequest request) {
        return ResponseEntity.ok(converterService.convert(request));
    }

    @GetMapping("/info")
    public ResponseEntity<Map<String, String>> getInfo() {
        return ResponseEntity.ok(Map.of("applicationName", appName));
    }

    @GetMapping("/profile")
    public ResponseEntity<Map<String, String>> getProfile() {
        return ResponseEntity.ok(Map.of("message", profileMessage));
    }

    @GetMapping("/rates")
    public ResponseEntity<List<RateProperties.RateEntry>> getRates() {
        return ResponseEntity.ok(rateProperties.rates());
    }

}
