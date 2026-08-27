package com.status.hybris.service;

import com.status.hybris.model.CodigoDesconto;
import com.status.hybris.repository.CodigoDescontoRepository;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class DescontoService {

    private final CodigoDescontoRepository descontoRepository;

    public DescontoService(CodigoDescontoRepository descontoRepository) {
        this.descontoRepository = descontoRepository;
    }

    public java.util.List<CodigoDesconto> listarTodos() {
    return descontoRepository.findAll();
    }

    public CodigoDesconto gerarCodigo(Long produtoId, Double percentual) {
        CodigoDesconto novoDesconto = new CodigoDesconto();
        
        // Gera um código único estilo "A1B2C3D4"
        String codigoGerado = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        
        novoDesconto.setCodigo(codigoGerado);
        novoDesconto.setPercentual(percentual);
        novoDesconto.setProdutoId(produtoId);
        novoDesconto.setAtivo(true);
        
        return descontoRepository.save(novoDesconto);
    }
}