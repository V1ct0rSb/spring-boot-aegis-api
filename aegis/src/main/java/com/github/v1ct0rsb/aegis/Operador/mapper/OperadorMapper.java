package com.github.v1ct0rsb.aegis.Operador.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.github.v1ct0rsb.aegis.Operador.dto.request.OperadorRegistroResquestDTO;
import com.github.v1ct0rsb.aegis.Operador.dto.response.OperadorResgistroResponseDTO;
import com.github.v1ct0rsb.aegis.Operador.entity.OperadorModel;

@Mapper(componentModel = "spring")
public interface OperadorMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "criadoEm", ignore = true)
    @Mapping(target = "atualizadoEm", ignore = true)
    @Mapping(target = "ativo", constant = "true")
    @Mapping(target = "senha", ignore = true)
    OperadorModel toEntity(OperadorRegistroResquestDTO dto);

    OperadorResgistroResponseDTO toRegistroResponse(OperadorModel model);
}
