package com.status.hybris.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String login; // Ex: "empresa-a" - serve como identificador único
    private String nome;
    private String senhaHash;

    // Construtor vazio (obrigatório para o Spring/Hibernate)
    public Empresa() {}

    // Construtor com parâmetros
    public Empresa(String login, String nome, String senhaHash) {
        this.login = login;
        this.nome = nome;
        this.senhaHash = senhaHash;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSenhaHash() { return senhaHash; }
    public void setSenhaHash(String senhaHash) { this.senhaHash = senhaHash; }
}