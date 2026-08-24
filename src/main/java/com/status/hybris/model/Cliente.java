package com.status.hybris.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Cliente {
    
    @Id
    private String id; // Ex: "empresa-a"
    private Double desconto;

    public Cliente() {}

    public Cliente(String id, Double desconto) {
        if (desconto == null) {
            throw new IllegalArgumentException("Desconto não pode ser nulo para o cliente: " + id);
        }
        this.id = id;
        this.desconto = desconto;
    }

    public String getId() { return id; }
    public Double getDesconto() { return desconto; }
}