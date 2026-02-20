package com.example.app.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@SuperBuilder 
public class CatEntity {
    private String name;
    private boolean indoor;
    private AddressEntity address;
    private String microchipId;
}