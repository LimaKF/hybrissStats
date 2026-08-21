package com.status.hybris;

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

// MODELO DE NEGOCIO
class Produto {
    public String nome;
    public double precoBase;

    public Produto(String nome, double precoBase) {
        this.nome = nome;
        this.precoBase = precoBase;
    }
}

// SERVICOS (SERVICES SPRING)
@Service
class PrecoService {
    // SIMULACAO DE VALORES COM DESCONTOS PARA EMPRESAS A E EMPRESAS B
    private final Map<String, Double> descontosClientes = Map.of(
        "empresa-a", 0.20, // 20% de desconto
        "empresa-b", 0.10  // 10% de desconto
    );

    public double calcularPrecoFinal(Produto produto, String clienteId) {
        double desconto = descontosClientes.getOrDefault(clienteId, 0.0);
        return produto.precoBase * (1 - desconto);
    }
}

// CONTROLLER
@RestController
@RequestMapping("/api/ecommerce")
class EcommerceController {

    private final PrecoService precoService;

    // DEPENDENCIAS
    public EcommerceController(PrecoService precoService) {
        this.precoService = precoService;
    }

    // MAPEAMENTO DE PREÇOS
    @GetMapping("/preco")
    public String obterPrecoB2B(@RequestParam String cliente) {
        Produto p = new Produto("Smartphone Samsung SDS", 5000.00);
        double precoFinal = precoService.calcularPrecoFinal(p, cliente);
        
        return String.format("Produto: %s | Cliente: %s | Preço Final B2B: R$ %.2f", 
                             p.nome, cliente, precoFinal);
    }
}