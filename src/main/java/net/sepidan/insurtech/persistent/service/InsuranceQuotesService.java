package net.sepidan.insurtech.persistent.service;

import lombok.RequiredArgsConstructor;
import net.sepidan.insurtech.dto.AggregateQuoteResponse;
import net.sepidan.insurtech.dto.CreateQuoteRequest;
import net.sepidan.insurtech.exception.ResourceNotFoundException;
import net.sepidan.insurtech.payload.response.QuoteResponse;
import net.sepidan.insurtech.persistent.domain.InsuranceProviders;
import net.sepidan.insurtech.persistent.domain.InsuranceQuotes;
import net.sepidan.insurtech.persistent.repository.InsuranceQuotesRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InsuranceQuotesService {

    private final InsuranceQuotesRepository insuranceQuotesRepository;
    private final InsuranceProvidersService insuranceProvidersService;

    private static final String QUOTES_CACHE = "quotesCache";

    @Transactional
    public QuoteResponse create(CreateQuoteRequest request) {
        InsuranceProviders provider = insuranceProvidersService.getSingle(request.providerTitle());

        BigDecimal taxAmount = request.taxAmount() != null ? request.taxAmount() : BigDecimal.ZERO;
        BigDecimal grandTotal = request.amount().add(taxAmount);

        InsuranceQuotes quote = new InsuranceQuotes();
        quote.setProvider(provider);
        quote.setCoverage(request.coverage());
        quote.setAmount(request.amount());
        quote.setTax_amount(taxAmount);
        quote.setGrandTotal(grandTotal);

        InsuranceQuotes saved = insuranceQuotesRepository.save(quote);
        return QuoteResponse.fromEntity(saved);
    }

    @Transactional(readOnly = true)
    public QuoteResponse getById(Long id) {
        InsuranceQuotes quote = insuranceQuotesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Quote not found with id: " + id));
        return QuoteResponse.fromEntity(quote);
    }

    @Transactional
    @CacheEvict(value = QUOTES_CACHE, key = "'aggregate'")
    public QuoteResponse update(Long id, CreateQuoteRequest request) {
        InsuranceQuotes quote = insuranceQuotesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Quote not found with id: " + id));

        InsuranceProviders provider = insuranceProvidersService.getSingle(request.providerTitle());

        BigDecimal taxAmount = request.taxAmount() != null ? request.taxAmount() : BigDecimal.ZERO;
        BigDecimal grandTotal = request.amount().add(taxAmount);

        quote.setProvider(provider);
        quote.setCoverage(request.coverage());
        quote.setAmount(request.amount());
        quote.setTax_amount(taxAmount);
        quote.setGrandTotal(grandTotal);

        InsuranceQuotes saved = insuranceQuotesRepository.save(quote);
        return QuoteResponse.fromEntity(saved);
    }

    @Transactional
    @CacheEvict(value = QUOTES_CACHE, key = "'aggregate'")
    public void delete(Long id) {
        InsuranceQuotes quote = insuranceQuotesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Quote not found with id: " + id));
        quote.setDeletedAt(ZonedDateTime.now());
        insuranceQuotesRepository.save(quote);
    }

    @Transactional(readOnly = true)
    public Page<QuoteResponse> getAll(Pageable pageable) {
        return insuranceQuotesRepository.findAll(pageable)
                .map(QuoteResponse::fromEntity);
    }

    @Transactional(readOnly = true)
    @Cacheable(value = QUOTES_CACHE, key = "'aggregate'")
    public AggregateQuoteResponse aggregate() {
        List<InsuranceQuotes> quotes = insuranceQuotesRepository.findAll();

        List<QuoteResponse> sortedQuotes = quotes.stream()
                .filter(q -> q.getDeletedAt() == null)
                .sorted((a, b) -> a.getGrandTotal().compareTo(b.getGrandTotal()))
                .map(QuoteResponse::fromEntity)
                .toList();

        QuoteResponse bestQuote = sortedQuotes.isEmpty() ? null : sortedQuotes.getFirst();

        return new AggregateQuoteResponse(bestQuote, sortedQuotes, "LOWEST_PRICE");
    }
}
