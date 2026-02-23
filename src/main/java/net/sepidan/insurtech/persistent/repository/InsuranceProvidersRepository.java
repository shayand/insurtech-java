package net.sepidan.insurtech.persistent.repository;

import net.sepidan.insurtech.dto.InsuranceProviderListDto;
import net.sepidan.insurtech.persistent.domain.InsuranceProviders;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;


public interface InsuranceProvidersRepository extends JpaRepository<InsuranceProviders, Long> {

    @Query("""
        SELECT new net.sepidan.insurtech.dto.InsuranceProviderListDto(p.title,p.logo,p.rate,p.createdAt,p.updatedAt)
         FROM InsuranceProviders p order by p.updatedAt
    """)
    Page<InsuranceProviderListDto> findAllDecorated(Pageable pageable);

    Optional<InsuranceProviders> findFirstByTitle(String title);

}