package com.status.hybris.controller;

import com.status.hybris.model.CodigoDesconto;
import com.status.hybris.service.DescontoService;
import java.time.LocalTime;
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

    @PostMapping("/gerar")
    public ResponseEntity<CodigoDesconto> gerar(
            @RequestParam Long produtoId,
            @RequestParam @org.springframework.format.annotation.DateTimeFormat(pattern = "HH:mm") LocalTime horario) {

        CodigoDesconto agendamentoGerado = descontoService.gerarCodigo(produtoId, horario);
        return ResponseEntity.ok(agendamentoGerado);
    }

    @GetMapping
    public ResponseEntity<List<CodigoDesconto>> listar() {
        return ResponseEntity.ok(descontoService.listarTodos());
    }
}