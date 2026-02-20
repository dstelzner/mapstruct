package com.example.app.mappers;

import java.util.Collection;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.app.dtos.BearDto;
import com.example.app.entities.BearEntity;

@Mapper(componentModel = "spring")
public interface BearMapper {
    @Mapping(source = "specie", target = "type")
    BearEntity toEntity(BearDto dto);

    @Mapping(source = "type", target = "specie")
    BearDto toEntity(BearEntity entity);


    Collection<BearEntity> toEntity(Collection<BearDto> dtos);
}
