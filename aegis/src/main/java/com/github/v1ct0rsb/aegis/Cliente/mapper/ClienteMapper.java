package com.github.v1ct0rsb.aegis.Cliente.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.github.v1ct0rsb.aegis.Cliente.dto.request.ClienteFiltroRequestDTO;
import com.github.v1ct0rsb.aegis.Cliente.dto.request.ClienteRegistroRequestDTO;
import com.github.v1ct0rsb.aegis.Cliente.dto.response.ClienteRegistroResponseDTO;
import com.github.v1ct0rsb.aegis.Cliente.dto.response.ClienteResponseDTO;
import com.github.v1ct0rsb.aegis.Cliente.entity.ClienteModel;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "criadoEm", ignore = true)
    @Mapping(target = "atualizadoEm", ignore = true)
    @Mapping(target = "ativo", constant = "true")
    @Mapping(target = "senha", ignore = true)
    ClienteModel toEntity(ClienteRegistroRequestDTO dto);

    ClienteResponseDTO toResponse(ClienteModel model);

    ClienteRegistroResponseDTO toRegistroResponse(ClienteModel model);

    @Mapping(target = "senha", ignore = true)
    @Mapping(target = "dataNascimento", ignore = true)
    @Mapping(target = "criadoEm", ignore = true)
    @Mapping(target = "atualizadoEm", ignore = true)
    ClienteModel toFilter(ClienteFiltroRequestDTO dto);
}
