package com.status.hybris.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Venda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long produtoId;
    private Long empresaId; // Alinhado com o escopo do projeto
    private double precoFinal;
    private LocalDateTime dataHora;
    private double precoVenda;

    public Venda() {}

    public Venda(Long produtoId, Long empresaId, double precoFinal, LocalDateTime dataHora) {
        this.produtoId = produtoId;
        this.empresaId = empresaId;
        this.precoFinal = precoFinal;
        this.dataHora = dataHora;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProdutoId() { return produtoId; }
    public void setProdutoId(Long produtoId) { this.produtoId = produtoId; }

    public Long getEmpresaId() { return empresaId; }
    public void setEmpresaId(Long empresaId) { this.empresaId = empresaId; }

    public double getPrecoFinal() { return precoFinal; }
    public void setPrecoFinal(double precoFinal) { this.precoFinal = precoFinal; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public double getPrecovenda() { return precoVenda; }
    public void setPrecovenda(Double precoVenda) { this.precoVenda = precoVenda; }
}