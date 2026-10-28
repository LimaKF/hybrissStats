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

    public PrecoService(EmpresaRepository empresaRepository,
                        CodigoDescontoRepository descontoRepository,
                        VendaRepository vendaRepository) {
        this.empresaRepository = empresaRepository;
        this.descontoRepository = descontoRepository;
        this.vendaRepository = vendaRepository;
    }

    public double calcularPrecoFinal(Produto p, String clienteLogin, String codigoDescontoStr) {
        // TODO: sem preço no Produto (agora é "data"), esse valor é só um placeholder.
        // Ajustar assim que soubermos como o Venda.java vai representar isso.
        double precoFinal = 0.0;

        // 1. Valida o horário/código, sem travar por conflito de agenda
        if (codigoDescontoStr != null && !codigoDescontoStr.isBlank()) {
            Optional<CodigoDesconto> optDesconto = descontoRepository.findByCodigo(codigoDescontoStr);

            if (optDesconto.isPresent() && optDesconto.get().isAtivo()) {
                CodigoDesconto agendamento = optDesconto.get();

                // Confirma que o horário é global ou pertence a este produto
                if (agendamento.getProdutoId() == null || agendamento.getProdutoId().equals(p.getId())) {
                    // Horário válido e ativo — não há bloqueio por conflito de agenda,
                    // apenas confirmamos a validade do código.
                }
            }
        }

        // 2. Registra a Venda automaticamente no banco
        Venda venda = new Venda();
        venda.setProdutoId(p.getId());
        venda.setPrecoFinal(precoFinal);
        venda.setDataHora(LocalDateTime.now());

        empresaRepository.findByLogin(clienteLogin).ifPresent(emp -> {
            venda.setEmpresaId(emp.getId());
        });

        vendaRepository.save(venda);

        return precoFinal;
    }
}