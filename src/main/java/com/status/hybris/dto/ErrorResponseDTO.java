package com.status.hybris.dto;

public class ErrorResponseDTO {
    private String erro;

    public ErrorResponseDTO(String erro) {
        this.erro = erro;
    }

    public String getErro() { return erro; }
}