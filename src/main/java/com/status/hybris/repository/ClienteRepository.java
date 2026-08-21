package com.status.hybris.repository;

import com.status.hybris.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, String> {
    // O JpaRepository já traz todos os métodos de salvar, deletar e buscar prontos!
}