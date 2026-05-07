package com.example.labcrud.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PirataDTO {
    private String name;

    private Double bounty;

    private String crew;

    private Boolean isAlive;
}
