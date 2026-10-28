package com.status.hybris.controller;

import com.status.hybris.model.Produto;
import com.status.hybris.service.PrecoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/ecommerce")
public class EcommerceController {

    private final PrecoService precoService;

    public EcommerceController(PrecoService precoService) {
        this.precoService = precoService;
    }

    @GetMapping("/preco")
    public String obterPrecoB2B(
            @RequestParam String cliente,
            @RequestParam(required = false) String codigoDesconto) {

        Produto p = new Produto();
        p.setNome("Smartphone Samsung SDS");
        p.setData(LocalDate.now());
        p.setId(1L);

        double precoFinal = precoService.calcularPrecoFinal(p, cliente, codigoDesconto);

        return String.format("Produto: %s | Data: %s | Cliente: %s | Código Aplicado: %s | Preço Final B2B: R$ %.2f",
                p.getNome(), p.getData(), cliente, (codigoDesconto != null ? codigoDesconto : "Nenhum"), precoFinal);
    }
}