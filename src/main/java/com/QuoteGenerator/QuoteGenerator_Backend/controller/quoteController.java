package com.QuoteGenerator.QuoteGenerator_Backend.controller;

import com.QuoteGenerator.QuoteGenerator_Backend.dto.QuoteResponse;
import com.QuoteGenerator.QuoteGenerator_Backend.service.quoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/QuoteGenerator")
public class quoteController {

    private final quoteService quoteService;

    public quoteController(quoteService quoteService) {
        this.quoteService = quoteService;
    }

    @GetMapping("/quote")
    public ResponseEntity<?> getQuote(
            @RequestParam(defaultValue = "motivational") String category) {
        try {
            QuoteResponse quote = quoteService.getQuote(category);
            return ResponseEntity.ok(quote);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }
}
