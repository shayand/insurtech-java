package net.sepidan.insurtech.dto;

import jakarta.validation.constraints.NotNull;
import net.sepidan.insurtech.constant.CoverageType;

import java.io.Serializable;
import java.math.BigDecimal;

public record CreateQuoteRequest(
        @NotNull String providerTitle,
        @NotNull CoverageType coverage,
        @NotNull BigDecimal amount,
        BigDecimal taxAmount
) implements Serializable {
}
