package com.github.v1ct0rsb.aegis.Cliente.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.github.v1ct0rsb.aegis.Cliente.entity.ClienteModel;

public interface ClienteRepository extends JpaRepository<ClienteModel, UUID> {

    Optional<ClienteModel> findByCpf(String cpf);

    boolean existsByCpf(String cpf);

    void deleteByCpf(String cpf);

    Optional<ClienteModel> findByCpfAndAtivoTrue(String cpf);
}
