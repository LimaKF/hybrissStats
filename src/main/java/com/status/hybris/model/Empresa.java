package com.status.hybris.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Empresa {

    @Id
    private String login; // Ex: "empresa-a" — serve como identificador único e usuário de login

    private String nome;
    private String senhaHash;

    public Empresa() {}

    public Empresa(String login, String nome, String senhaHash) {
        this.login = login;
        this.nome = nome;
        this.senhaHash = senhaHash;
    }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getSenhaHash() { return senhaHash; }
    public void setSenhaHash(String senhaHash) { this.senhaHash = senhaHash; }
}