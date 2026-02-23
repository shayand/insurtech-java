package net.sepidan.insurtech.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sepidan.insurtech.annotation.RateLimit;
import net.sepidan.insurtech.dto.CreateQuoteRequest;
import net.sepidan.insurtech.dto.InsuranceProviderListDto;
import net.sepidan.insurtech.payload.response.QuoteResponse;
import net.sepidan.insurtech.persistent.service.InsuranceProvidersService;
import net.sepidan.insurtech.persistent.service.InsuranceQuotesService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.TimeUnit;


@RestController
@RequestMapping(path = "provider")
@Tag(name = "Provider Admin", description = "Provider Controller")
@AllArgsConstructor
@Slf4j
public class ProviderAdminController extends BaseController {

  private final InsuranceProvidersService insuranceProvidersService;

  @GetMapping
  @RateLimit(name = "insurance-provider-list", permits = 10, per = 1, key = RateLimit.KeyType.IP, unit = TimeUnit.MINUTES)
  public ResponseEntity<Page<InsuranceProviderListDto>> getAll(
          @RequestParam(defaultValue = "0") int page,
          @RequestParam(defaultValue = "10") int size,
          @RequestParam(defaultValue = "id") String sortBy,
          @RequestParam(defaultValue = "true") boolean ascending) {
    Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
    PageRequest pageable = PageRequest.of(page, size, sort);
    return ResponseEntity.ok(insuranceProvidersService.list(page, size, sortBy, ascending));
  }
}
