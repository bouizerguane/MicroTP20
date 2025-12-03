package com.example.Voiture.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VoitureResponse {
    private Long id;
    private String brand;
    private String model;
    private String matricule;
    private Client client;
}