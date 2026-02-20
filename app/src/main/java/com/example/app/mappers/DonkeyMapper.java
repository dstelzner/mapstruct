package com.example.app.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.app.dtos.DonkeyDto;
import com.example.app.entities.DonkeyEntity;

@Mapper(componentModel = "spring")
public interface DonkeyMapper {
    @Mapping(target = "color", defaultValue = "brown")
    DonkeyDto toDto(DonkeyEntity entity);
}
