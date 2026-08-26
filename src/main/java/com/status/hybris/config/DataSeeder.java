package com.status.hybris.config;

import com.status.hybris.model.Empresa;
import com.status.hybris.repository.EmpresaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder; // <-- Importante
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final EmpresaRepository empresaRepository;
    private final PasswordEncoder passwordEncoder; // <-- Adicionar aqui

    // Atualizar o construtor para receber o PasswordEncoder
    public DataSeeder(EmpresaRepository empresaRepository, PasswordEncoder passwordEncoder) {
        this.empresaRepository = empresaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (empresaRepository.count() == 0) {
            // Usando o passwordEncoder.encode() na senha!
            empresaRepository.save(new Empresa("empresa-a", "Empresa A", passwordEncoder.encode("senha123")));
        }
    }
}