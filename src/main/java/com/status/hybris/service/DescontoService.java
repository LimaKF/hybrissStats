package com.status.hybris.service;

import com.status.hybris.model.CodigoDesconto;
import com.status.hybris.repository.CodigoDescontoRepository;
import org.springframework.stereotype.Service;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Service
public class DescontoService {

    private final CodigoDescontoRepository descontoRepository;

    public DescontoService(CodigoDescontoRepository descontoRepository) {
        this.descontoRepository = descontoRepository;
    }

    public List<CodigoDesconto> listarTodos() {
        return descontoRepository.findAll();
    }

    public CodigoDesconto gerarCodigo(Long produtoId, LocalTime horario) {
        CodigoDesconto novoAgendamento = new CodigoDesconto();

        String codigoGerado = UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        novoAgendamento.setCodigo(codigoGerado);
        novoAgendamento.setHorario(horario);
        novoAgendamento.setProdutoId(produtoId);
        novoAgendamento.setAtivo(true);

        return descontoRepository.save(novoAgendamento);
    }
}