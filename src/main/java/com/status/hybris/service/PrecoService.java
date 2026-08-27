package com.status.hybris.service;

import com.status.hybris.model.Produto;
import com.status.hybris.model.CodigoDesconto;
import com.status.hybris.model.Venda;
import com.status.hybris.repository.EmpresaRepository;
import com.status.hybris.repository.VendaRepository;
import com.status.hybris.repository.CodigoDescontoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PrecoService {

    private final EmpresaRepository empresaRepository;
    private final CodigoDescontoRepository descontoRepository;
    private final VendaRepository vendaRepository;

    // Apenas UM construtor com todas as injeções de dependência
    public PrecoService(EmpresaRepository empresaRepository, 
                        CodigoDescontoRepository descontoRepository,
                        VendaRepository vendaRepository) {
        this.empresaRepository = empresaRepository;
        this.descontoRepository = descontoRepository;
        this.vendaRepository = vendaRepository;
    }

    public double calcularPrecoFinal(Produto p, String clienteLogin, String codigoDescontoStr) {
        double precoFinal = p.getPrecoBase();

        // 1. Aplica o desconto se o código for válido
        if (codigoDescontoStr != null && !codigoDescontoStr.isBlank()) {
            Optional<CodigoDesconto> optDesconto = descontoRepository.findByCodigo(codigoDescontoStr);
            
            if (optDesconto.isPresent() && optDesconto.get().isAtivo()) {
                CodigoDesconto desconto = optDesconto.get();
                
                // Valida se o desconto é global ou para este produto específico
                if (desconto.getProdutoId() == null || desconto.getProdutoId().equals(p.getId())) {
                    double valorDesconto = precoFinal * (desconto.getPercentual() / 100.0);
                    precoFinal -= valorDesconto;
                }
            }
        }
        
        // 2. Registra a Venda automaticamente no banco
        Venda venda = new Venda();
        venda.setProdutoId(p.getId());
        venda.setPrecoFinal(precoFinal);
        venda.setDataHora(LocalDateTime.now());
        
        // Busca a empresa pelo login (fornecido na requisição) para atrelar o ID
        empresaRepository.findByLogin(clienteLogin).ifPresent(emp -> {
            venda.setEmpresaId(emp.getId());
        });
        
        vendaRepository.save(venda);

        return precoFinal;
    }
}