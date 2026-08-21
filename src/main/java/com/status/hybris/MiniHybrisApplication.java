package com.status.hybris;

import com.status.hybris.model.Cliente;
import com.status.hybris.repository.ClienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MiniHybrisApplication {
    public static void main(String[] args) {
        SpringApplication.run(MiniHybrisApplication.class, args);
    }

    // Roda automaticamente ao iniciar e salva os clientes na tabela
    @Bean
    CommandLineRunner initDatabase(ClienteRepository repository) {
        return args -> {
            repository.save(new Cliente("empresa-a", 0.20));
            repository.save(new Cliente("empresa-b", 0.10));
            System.out.println(">>> Banco de dados populado com sucesso! <<<");
        };
    }
}