package net.sepidan.insurtech.persistent.repository;

import net.sepidan.insurtech.persistent.domain.InsuranceQuotes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceQuotesRepository extends JpaRepository<InsuranceQuotes, Long> {
}