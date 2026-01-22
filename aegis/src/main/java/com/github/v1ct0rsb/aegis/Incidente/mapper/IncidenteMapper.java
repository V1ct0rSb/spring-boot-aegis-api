package com.github.v1ct0rsb.aegis.Incidente.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.github.v1ct0rsb.aegis.Incidente.dto.request.IncidenteRegistroRequestDTO;
import com.github.v1ct0rsb.aegis.Incidente.dto.response.IncidenteResponseDTO;
import com.github.v1ct0rsb.aegis.Incidente.dto.response.IncidenteRegistroResponseDTO;
import com.github.v1ct0rsb.aegis.Incidente.entity.IncidenteModel;

@Mapper(componentModel = "spring")
public interface IncidenteMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "criadoEm", ignore = true)
    @Mapping(target = "atualizadoEm", ignore = true)
    @Mapping(target = "status", expression = "java(com.github.v1ct0rsb.aegis.Operador.entity.enums.StatusEnum.RECEBIDO)")
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "operadorResponsavel", ignore = true)
    IncidenteModel toEntity(IncidenteRegistroRequestDTO dto);

    @Mapping(source = "cliente.id", target = "cliente_id")
    @Mapping(source = "operadorResponsavel.id", target = "operador_id")
    @Mapping(source = "categoria", target = "categoria")
    IncidenteRegistroResponseDTO toResponse(IncidenteModel model);


    @Mapping(source = "categoria", target = "categoria")
    @Mapping(source = "status", target = "status")
    IncidenteResponseDTO toResponseIncidente(IncidenteModel model);
}
