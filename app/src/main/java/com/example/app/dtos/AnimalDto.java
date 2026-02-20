package com.example.app.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
public class AnimalDto {
    private String name;
    private String especie;
    private int age;
}