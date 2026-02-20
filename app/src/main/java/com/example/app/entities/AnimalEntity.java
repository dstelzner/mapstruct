package com.example.app.entities;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
public class AnimalEntity {
    private String name;
    private String especie;
    private int age;
}