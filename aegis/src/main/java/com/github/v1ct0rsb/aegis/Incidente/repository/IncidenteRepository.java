package com.github.v1ct0rsb.aegis.Incidente.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.github.v1ct0rsb.aegis.Incidente.entity.IncidenteModel;

public interface IncidenteRepository extends JpaRepository<IncidenteModel, UUID> {
    List<IncidenteModel> findByClienteId(UUID id);

    List<IncidenteModel> findByOperadorResponsavelId(UUID id);
}
