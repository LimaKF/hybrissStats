package com.status.hybris.controller;

import com.status.hybris.model.CodigoDesconto;
import com.status.hybris.repository.CodigoDescontoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/descontos")
public class DescontoController {

    private final CodigoDescontoRepository repository;

    public DescontoController(CodigoDescontoRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/gerar")
    public ResponseEntity<CodigoDesconto> gerarCodigo(@RequestBody CodigoDesconto request) {
        // Gera um código alfanumérico único (Ex: HYB-A1B2C3)
        String codigoGerado = "HYB-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        
        request.setCodigo(codigoGerado);
        request.setAtivo(true);
        
        CodigoDesconto salvo = repository.save(request);
        return ResponseEntity.ok(salvo);
    }
}