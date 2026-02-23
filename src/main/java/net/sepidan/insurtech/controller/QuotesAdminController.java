package net.sepidan.insurtech.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sepidan.insurtech.annotation.RateLimit;
import net.sepidan.insurtech.dto.CreateQuoteRequest;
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
@RequestMapping(path = "quote")
@Tag(name = "Quotes Admin", description = "Quotes Controller")
@AllArgsConstructor
@Slf4j
public class QuotesAdminController extends BaseController {

  private final InsuranceProvidersService insuranceProvidersService;
  private final InsuranceQuotesService insuranceQuotesService;

  @PostMapping
  public ResponseEntity<QuoteResponse> create(@Valid @RequestBody CreateQuoteRequest request) {
    return ResponseEntity.status(HttpStatus.CREATED)
            .body(insuranceQuotesService.create(request));
  }

  @GetMapping("/{id}")
  public ResponseEntity<QuoteResponse> getById(@PathVariable Long id) {
    return ResponseEntity.ok(insuranceQuotesService.getById(id));
  }

  @PutMapping("/{id}")
  public ResponseEntity<QuoteResponse> update(
          @PathVariable Long id,
          @Valid @RequestBody CreateQuoteRequest request) {
    return ResponseEntity.ok(insuranceQuotesService.update(id, request));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    insuranceQuotesService.delete(id);
    return ResponseEntity.noContent().build();
  }

  @GetMapping
  @RateLimit(name = "insurance-quotes-list", permits = 10, per = 1, key = RateLimit.KeyType.IP, unit = TimeUnit.MINUTES)
  public ResponseEntity<Page<QuoteResponse>> getAll(
          @RequestParam(defaultValue = "0") int page,
          @RequestParam(defaultValue = "10") int size,
          @RequestParam(defaultValue = "id") String sortBy,
          @RequestParam(defaultValue = "true") boolean ascending) {
    Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
    PageRequest pageable = PageRequest.of(page, size, sort);
    return ResponseEntity.ok(insuranceQuotesService.getAll(pageable));
  }
}
