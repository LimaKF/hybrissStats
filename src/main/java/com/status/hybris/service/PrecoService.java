package com.status.hybris.service;

import com.status.hybris.model.Cliente;
import com.status.hybris.model.Produto;
import com.status.hybris.exception.ClienteNaoEncontradoException;
import com.status.hybris.repository.ClienteRepository;
import org.springframework.stereotype.Service;

@Service
public class PrecoService {
    
    private final ClienteRepository clienteRepository;

    public PrecoService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public double calcularPrecoFinal(Produto produto, String clienteId) {
        // Agora busca no Banco de Dados. Se não achar, já lança a nossa exceção customizada!
        Cliente cliente = clienteRepository.findById(clienteId)
            .orElseThrow(() -> new ClienteNaoEncontradoException("Erro: Cliente '" + clienteId + "' não possui contrato ativo ou não existe."));
        
        return produto.getPrecoBase() * (1 - cliente.getDesconto());
    }
    
}