package com.example.app.mappers;

import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.example.app.dtos.CatDto;
import com.example.app.entities.CatEntity;
import com.example.app.entities.JaguarEntity;
import com.example.app.entities.MaineCoonEntity;
import com.example.app.utils.CatType;

@Mapper(componentModel = "spring")
public interface CatMapper {
    @Mapping(source = "microchipId", target = "microchipId", defaultExpression = "java(java.util.UUID.randomUUID().toString())")
    CatEntity toEntity(CatDto dto);

    CatDto toDto(CatEntity entity);

    @BeforeMapping()
    default void setDtoType(CatEntity entity, @MappingTarget CatDto.CatDtoBuilder dto) {
        if(entity instanceof JaguarEntity)
            dto.type(CatType.WILD);
        if(entity instanceof MaineCoonEntity)
            dto.type(CatType.DOMESTIC);
    }
}
