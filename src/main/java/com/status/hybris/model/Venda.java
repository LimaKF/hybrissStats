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
    private String empresaLogin; 
    private double precoFinal;
    private LocalDateTime dataHora;

    public Venda() {}

    public Venda(Long produtoId, String empresaLogin, double precoFinal, LocalDateTime dataHora) {
        this.produtoId = produtoId;
        this.empresaLogin = empresaLogin;
        this.precoFinal = precoFinal;
        this.dataHora = dataHora;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProdutoId() { return produtoId; }
    public void setProdutoId(Long produtoId) { this.produtoId = produtoId; }

    public String getEmpresaLogin() { return empresaLogin; }
    public void setEmpresaLogin(String empresaLogin) { this.empresaLogin = empresaLogin; }

    public double getPrecoFinal() { return precoFinal; }
    public void setPrecoFinal(double precoFinal) { this.precoFinal = precoFinal; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
}