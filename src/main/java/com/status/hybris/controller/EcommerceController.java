package com.status.hybris.controller;

import com.status.hybris.model.Produto;
import com.status.hybris.service.PrecoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ecommerce")
public class EcommerceController {

    private final PrecoService precoService;

    public EcommerceController(PrecoService precoService) {
        this.precoService = precoService;
    }

    @GetMapping("/preco")
    public String obterPrecoB2B(@RequestParam String cliente) {
        Produto p = new Produto("Smartphone Samsung SDS", 5000.00);
        double precoFinal = precoService.calcularPrecoFinal(p, cliente);
        
        return String.format("Produto: %s | Cliente: %s | Preço Final B2B: R$ %.2f", 
                             p.getNome(), cliente, precoFinal);
    }
}