package com.example.app.mappers;

import org.junit.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.Assert.*;

import com.example.app.dtos.CatDto;
import com.example.app.entities.CatEntity;
import com.example.app.entities.JaguarEntity;
import com.example.app.entities.MaineCoonEntity;
import com.example.app.utils.CatType;

public class CatMapperTest {

    private final CatMapper mapper = Mappers.getMapper(CatMapper.class);

    @Test
    public void toDto_setsTypeForJaguar() {
        JaguarEntity jaguar = new JaguarEntity();
        jaguar.setName("Shere Khan");

        CatDto dto = mapper.toDto(jaguar);

        assertNotNull(dto);
        assertEquals(CatType.WILD, dto.getType());
    }

    @Test
    public void toDto_setsTypeForMaineCoon() {
        MaineCoonEntity maine = new MaineCoonEntity();
        maine.setName("Big Fluff");

        CatDto dto = mapper.toDto(maine);

        assertNotNull(dto);
        assertEquals(CatType.DOMESTIC, dto.getType());
    }

    @Test
    public void toEntity_generatesMicrochipId_whenMissing() {
        CatDto dto = CatDto.builder()
            .name("Whiskers")
            .build();

        CatEntity entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertNotNull(entity.getMicrochipId());
    }
}