package com.example.app.dtos;

import com.example.app.utils.CatType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
public class CatDto {
    private String name;
    private boolean indoor;
    private AddressDto address;
    private String microchipId;
    private CatType type; 
}