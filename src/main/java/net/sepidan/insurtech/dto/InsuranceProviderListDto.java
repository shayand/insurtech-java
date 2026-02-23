package net.sepidan.insurtech.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.ZonedDateTime;

/**
 * DTO for {@link net.sepidan.insurtech.persistent.domain.InsuranceProviders}
 */
@Schema(name = "Insurance Provider Response", description = "It show the list of providers.")
public record InsuranceProviderListDto(String title, String logo, BigDecimal rate, ZonedDateTime createdAt,
                                       ZonedDateTime updatedAt) implements Serializable {
}