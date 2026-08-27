package com.status.hybris.controller;

import com.status.hybris.model.CodigoDesconto;
import com.status.hybris.service.DescontoService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/descontos")
public class DescontoController {

    private final DescontoService descontoService;

    public DescontoController(DescontoService descontoService) {
        this.descontoService = descontoService;
    }

    // Rota POST /api/descontos/gerar
    
    @PostMapping("/gerar")
    public ResponseEntity<CodigoDesconto> gerar(
            @RequestParam Long produtoId, 
            @RequestParam Double percentual) {
        
        CodigoDesconto descontoGerado = descontoService.gerarCodigo(produtoId, percentual);
        return ResponseEntity.ok(descontoGerado);
    }

    @GetMapping
    public ResponseEntity<List<CodigoDesconto>> listar() {
        return ResponseEntity.ok(descontoService.listarTodos());
    }
    
}