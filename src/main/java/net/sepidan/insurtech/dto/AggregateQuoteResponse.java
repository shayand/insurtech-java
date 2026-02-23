package net.sepidan.insurtech.dto;

import net.sepidan.insurtech.payload.response.QuoteResponse;

import java.io.Serializable;
import java.util.List;

public record AggregateQuoteResponse(
        QuoteResponse bestQuote,
        List<QuoteResponse> sortedQuotes,
        String criteria
) implements Serializable {
}
