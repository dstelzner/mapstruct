package com.example.app.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
public class BearDto {
    private String specie;
    private double weight;
    private int age;
    private boolean hibernating;
}
