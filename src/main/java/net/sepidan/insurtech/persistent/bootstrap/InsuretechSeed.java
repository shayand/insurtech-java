package net.sepidan.insurtech.persistent.bootstrap;

import lombok.AllArgsConstructor;
import net.sepidan.insurtech.persistent.service.InsuranceProvidersService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class InsuretechSeed implements CommandLineRunner {

    private final InsuranceProvidersService service;

    @Override
    public void run(String... args) throws Exception {
        service.seedData();
    }
}
