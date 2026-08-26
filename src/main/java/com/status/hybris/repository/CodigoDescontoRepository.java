package com.status.hybris.repository;

import com.status.hybris.model.CodigoDesconto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CodigoDescontoRepository extends JpaRepository<CodigoDesconto, Long> {
    Optional<CodigoDesconto> findByCodigo(String codigo);
}