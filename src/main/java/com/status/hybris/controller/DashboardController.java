package com.status.hybris.controller;

import com.status.hybris.model.Produto;
import com.status.hybris.model.Venda;
import com.status.hybris.repository.ProdutoRepository;
import com.status.hybris.repository.VendaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final VendaRepository vendaRepository;
    private final ProdutoRepository produtoRepository;

    public DashboardController(VendaRepository vendaRepository, ProdutoRepository produtoRepository) {
        this.vendaRepository = vendaRepository;
        this.produtoRepository = produtoRepository;
    }

    @GetMapping("/resumo")
    public ResponseEntity<Map<String, Object>> getResumo() {
        List<Venda> todasAsVendas = vendaRepository.findAll();

        double receitaTotal = todasAsVendas.stream().mapToDouble(Venda::getPrecoFinal).sum();
        int totalVendas = todasAsVendas.size();

        Map<Long, Double> receitaPorProdutoId = todasAsVendas.stream()
            .collect(Collectors.groupingBy(Venda::getProdutoId, Collectors.summingDouble(Venda::getPrecoFinal)));

        // Troca o ID pelo nome do produto, pra ficar legível no gráfico
        Map<String, Double> receitaPorProduto = new LinkedHashMap<>();
        for (Map.Entry<Long, Double> entry : receitaPorProdutoId.entrySet()) {
            String nome = produtoRepository.findById(entry.getKey())
                .map(Produto::getNome)
                .orElse("Produto #" + entry.getKey());
            receitaPorProduto.put(nome, entry.getValue());
        }

        Map<String, Object> resumo = new HashMap<>();
        resumo.put("totalVendas", totalVendas);
        resumo.put("receitaTotal", receitaTotal);
        resumo.put("receitaPorProduto", receitaPorProduto);

        return ResponseEntity.ok(resumo);
    }
}