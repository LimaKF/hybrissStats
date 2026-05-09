package com.estudo.hybris;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@SpringBootApplication
public class MiniHybrisApplication {
    public static void main(String[] args) {
        SpringApplication.run(MiniHybrisApplication.class, args);
    }
}

// --- 1. MODELO (A entidade que representa o negócio) ---
class Produto {
    public String nome;
    public double precoBase;

    public Produto(String nome, double precoBase) {
        this.nome = nome;
        this.precoBase = precoBase;
    }
}

// --- 2. SERVICE (Onde a mágica do Spring e do B2B acontece) ---
@Service
class PrecoService {
    // Simulando um banco de dados de descontos por CNPJ
    private final Map<String, Double> descontosClientes = Map.of(
        "empresa-a", 0.20, // 20% de desconto
        "empresa-b", 0.10  // 10% de desconto
    );

    public double calcularPrecoFinal(Produto produto, String clienteId) {
        double desconto = descontosClientes.getOrDefault(clienteId, 0.0);
        return produto.precoBase * (1 - desconto);
    }
}

// --- 3. CONTROLLER (A porta de entrada da API) ---
@RestController
@RequestMapping("/api/ecommerce")
class EcommerceController {

    private final PrecoService precoService;

    // Injeção de Dependência via Construtor (Boa prática!)
    public EcommerceController(PrecoService precoService) {
        this.precoService = precoService;
    }

    @GetMapping("/preco")
    public String obterPrecoB2B(@RequestParam String cliente) {
        Produto p = new Produto("Smartphone Samsung SDS", 5000.00);
        double precoFinal = precoService.calcularPrecoFinal(p, cliente);
        
        return String.format("Produto: %s | Cliente: %s | Preço Final B2B: R$ %.2f", 
                             p.nome, cliente, precoFinal);
    }
}