package com.status.hybris.dto;

public class ErrorResponseDTO {

    private String erro;      // mensagem
    private int codigo;       // 0 = não encontrado, 1 = erro encontrado
    private boolean encontrado;

    // Construtor antigo: continua funcionando no GlobalExceptionHandler
    public ErrorResponseDTO(String erro) {
        this.erro = erro;
        this.codigo = 1;
        this.encontrado = true;
    }

    // Novo construtor, com código explícito
    public ErrorResponseDTO(int codigo, String erro) {
        this.codigo = codigo;
        this.erro = erro;
        this.encontrado = (codigo == 1);
    }

    public String getErro() { return erro; }
    public int getCodigo() { return codigo; }
    public boolean isEncontrado() { return encontrado; }
}