package com.github.v1ct0rsb.aegis.Operador.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.github.v1ct0rsb.aegis.Operador.entity.OperadorModel;
import com.github.v1ct0rsb.aegis.Operador.entity.enums.TipoOperadorEnum;

public interface OperadorRepository extends JpaRepository<OperadorModel, UUID> {
    boolean existsByEmail(String email);

    Optional<OperadorModel> findByEmail(String email);
    Optional<OperadorModel> findFirstByTipoOperador(TipoOperadorEnum tipoOperador);
}
