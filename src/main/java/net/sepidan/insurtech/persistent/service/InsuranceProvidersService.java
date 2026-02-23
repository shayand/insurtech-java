package net.sepidan.insurtech.persistent.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sepidan.insurtech.dto.InsuranceProviderListDto;
import net.sepidan.insurtech.exception.ResourceNotFoundException;
import net.sepidan.insurtech.persistent.domain.InsuranceProviders;
import net.sepidan.insurtech.persistent.repository.InsuranceProvidersRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class InsuranceProvidersService {
    private final InsuranceProvidersRepository insuranceProvidersRepository;

    public Page<InsuranceProviderListDto> list(int page, int size, String sortBy, boolean ascending) {
        Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return insuranceProvidersRepository.findAllDecorated(pageable);
    }

    public InsuranceProviders getSingle(String title) {
        log.info("provider is inquiring {}",title);
        return insuranceProvidersRepository.findFirstByTitle(title).orElseThrow(() -> new ResourceNotFoundException(title));
    }

    public void seedData() {
        if (insuranceProvidersRepository.count() == 0) {
            insuranceProvidersRepository.save(new InsuranceProviders("UAE-HEALTH"));
            insuranceProvidersRepository.save(new InsuranceProviders("QA-HEALTH"));
            insuranceProvidersRepository.save(new InsuranceProviders("KSA-HEALTH"));
        }
    }
}
