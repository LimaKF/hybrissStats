package com.status.hybris.controller;

import com.status.hybris.model.Produto;
import com.status.hybris.service.PrecoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ecommerce")
public class EcommerceController {

    private final PrecoService precoService;

    // Removemos o VendaRepository daqui, pois o PrecoService já cuida disso!
    public EcommerceController(PrecoService precoService) {
        this.precoService = precoService;
    }

    @GetMapping("/preco")
    public String obterPrecoB2B(
            @RequestParam String cliente,
            @RequestParam(required = false) String codigoDesconto) {

        Produto p = new Produto();
        p.setNome("Smartphone Samsung SDS");
        p.setPrecoBase(5000.00);
        p.setId(1L);

        // O PrecoService já calcula o preço E salva a venda automaticamente no banco
        double precoFinal = precoService.calcularPrecoFinal(p, cliente, codigoDesconto);

        return String.format("Produto: %s | Cliente: %s | Código Aplicado: %s | Preço Final B2B: R$ %.2f",
                p.getNome(), cliente, (codigoDesconto != null ? codigoDesconto : "Nenhum"), precoFinal);
    }
}