package com.status.hybris.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Produto {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Todo banco precisa de uma chave primária
    
    private String nome;
    private double precoBase;

    // O JPA (Hibernate) exige um construtor vazio
    public Produto() {}

    public Produto(String nome, double precoBase) {
        this.nome = nome;
        this.precoBase = precoBase;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public double getPrecoBase() { return precoBase; }
}