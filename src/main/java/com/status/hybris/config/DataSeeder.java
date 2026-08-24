package com.status.hybris.config;

import com.status.hybris.model.Cliente;
import com.status.hybris.repository.ClienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ClienteRepository clienteRepository;

    public DataSeeder(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public void run(String... args) {
        if (clienteRepository.count() == 0) {
            clienteRepository.save(new Cliente("empresa-a", 0.20));
            clienteRepository.save(new Cliente("empresa-b", 0.10));
            clienteRepository.save(new Cliente("Gabriel", 0.30));
        }
    }
}