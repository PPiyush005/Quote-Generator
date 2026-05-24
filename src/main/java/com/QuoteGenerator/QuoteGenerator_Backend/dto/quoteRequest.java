package com.QuoteGenerator.QuoteGenerator_Backend.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class quoteRequest {
    private String category;
}
