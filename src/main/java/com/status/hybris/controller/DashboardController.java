package com.status.hybris.controller;

import com.status.hybris.model.Venda;
import com.status.hybris.repository.VendaRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final VendaRepository vendaRepository;

    public DashboardController(VendaRepository vendaRepository) {
        this.vendaRepository = vendaRepository;
    }

    @GetMapping("/resumo")
    public Map<String, Object> obterResumoDashboard() {
        List<Venda> vendas = vendaRepository.findAll();
        
        // 1. Calcula a Receita Total
        double receitaTotal = vendas.stream()
                                    .mapToDouble(Venda::getPrecoFinal)
                                    .sum();
        
        // 2. Conta o Total de Vendas
        int totalVendas = vendas.size();
        
        // 3. Agrupa as vendas por Produto (Ex: Produto ID 1 teve X vendas)
        Map<Long, Long> vendasPorProduto = vendas.stream()
                .collect(Collectors.groupingBy(Venda::getProdutoId, Collectors.counting()));
        
        // Monta o JSON de resposta perfeitinho pro gráfico do Angular consumir
        Map<String, Object> resumo = new HashMap<>();
        resumo.put("totalVendas", totalVendas);
        resumo.put("receitaTotal", receitaTotal);
        resumo.put("vendasPorProduto", vendasPorProduto);
        resumo.put("ultimasVendas", vendas); // Manda o histórico também
        
        return resumo;
    }
}