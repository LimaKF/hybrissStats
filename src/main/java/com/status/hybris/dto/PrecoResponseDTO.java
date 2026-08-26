package com.status.hybris.dto;

public class PrecoResponseDTO {
    private String produto;
    private String cliente;
    private double precoFinal;

    public PrecoResponseDTO(String produto, String cliente, double precoFinal) {
        this.produto = produto;
        this.cliente = cliente;
        this.precoFinal = precoFinal;
    }

    public String getProduto() { return produto; }
    public String getCliente() { return cliente; }
    public double getPrecoFinal() { return precoFinal; }
}