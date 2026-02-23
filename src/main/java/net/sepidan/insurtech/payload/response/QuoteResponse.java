package net.sepidan.insurtech.payload.response;

import net.sepidan.insurtech.constant.CoverageType;
import net.sepidan.insurtech.persistent.domain.InsuranceQuotes;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.ZonedDateTime;

public record QuoteResponse(
        Long id,
        Long providerId,
        String providerTitle,
        CoverageType coverage,
        BigDecimal amount,
        BigDecimal taxAmount,
        BigDecimal grandTotal,
        ZonedDateTime createdAt,
        ZonedDateTime updatedAt
) implements Serializable {
    public static QuoteResponse fromEntity(InsuranceQuotes quote) {
        return new QuoteResponse(
                quote.getId(),
                quote.getProvider().getId(),
                quote.getProvider().getTitle(),
                quote.getCoverage(),
                quote.getAmount(),
                quote.getTax_amount(),
                quote.getGrandTotal(),
                quote.getCreatedAt(),
                quote.getUpdatedAt()
        );
    }
}
