package com.status.hybris.service;

import com.status.hybris.model.Produto;
import com.status.hybris.model.CodigoDesconto;
import com.status.hybris.repository.EmpresaRepository;
import com.status.hybris.repository.CodigoDescontoRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PrecoService {

    private final EmpresaRepository empresaRepository;
    private final CodigoDescontoRepository descontoRepository;

    public PrecoService(EmpresaRepository empresaRepository, CodigoDescontoRepository descontoRepository) {
        this.empresaRepository = empresaRepository;
        this.descontoRepository = descontoRepository;
    }

    public double calcularPrecoFinal(Produto p, String clienteLogin, String codigoDescontoStr) {
        double precoFinal = p.getPrecoBase();

        // Se o cliente enviou um código, vamos tentar aplicar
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
        
        return precoFinal;
    }
}