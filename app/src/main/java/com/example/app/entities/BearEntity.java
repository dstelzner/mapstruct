package com.example.app.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder
public class BearEntity {
    private String type;
    private double weight;
    private int age;
    private boolean hibernating;
}
