package net.sepidan.insurtech.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sepidan.insurtech.dto.AggregateQuoteResponse;
import net.sepidan.insurtech.persistent.service.InsuranceQuotesService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/quotes")
@Tag(name = "Quotes", description = "Insurance Quotes Controller")
@AllArgsConstructor
@Slf4j
public class InsuranceQuotesController extends BaseController {

    private final InsuranceQuotesService insuranceQuotesService;

    @GetMapping("/aggregate")
    public ResponseEntity<AggregateQuoteResponse> aggregate() {
        return ResponseEntity.ok(insuranceQuotesService.aggregate());
    }
}
