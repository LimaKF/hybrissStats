package com.status.hybris.controller;

import com.status.hybris.model.Produto;
import com.status.hybris.model.Venda;
import com.status.hybris.repository.VendaRepository;
import com.status.hybris.service.PrecoService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/ecommerce")
public class EcommerceController {

    private final PrecoService precoService;
    private final VendaRepository vendaRepository;

    public EcommerceController(PrecoService precoService, VendaRepository vendaRepository) {
        this.precoService = precoService;
        this.vendaRepository = vendaRepository;
    }

    @GetMapping("/preco")
    public String obterPrecoB2B(
            @RequestParam String cliente, 
            @RequestParam(required = false) String codigoDesconto) {
        
        Produto p = new Produto("Smartphone Samsung SDS", 5000.00);
        p.setId(1L); 
        
        double precoFinal = precoService.calcularPrecoFinal(p, cliente, codigoDesconto);
        
        // Registrando a Venda automaticamente no banco
        Venda novaVenda = new Venda(p.getId(), cliente, precoFinal, LocalDateTime.now());
        vendaRepository.save(novaVenda);
        
        return String.format("Produto: %s | Cliente: %s | Código Aplicado: %s | Preço Final B2B: R$ %.2f", 
                             p.getNome(), cliente, (codigoDesconto != null ? codigoDesconto : "Nenhum"), precoFinal);
    }
}