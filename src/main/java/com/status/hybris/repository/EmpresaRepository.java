package com.status.hybris.repository;

import com.status.hybris.model.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
    
    // Adicione esta linha mágica aqui:
    Optional<Empresa> findByLogin(String login);
    
}