package com.example.app.mappers;

import org.mapstruct.Mapper;
import com.example.app.entities.AnimalEntity;
import com.example.app.dtos.AnimalDto;

@Mapper(componentModel = "spring")
public interface AnimalMapper {
    AnimalEntity toEntity(AnimalDto dto);
    AnimalDto toDto(AnimalEntity entity);
}
