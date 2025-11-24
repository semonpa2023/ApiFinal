package com.cazadores.apics.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActualizarPosicionRequest {
    private Long pilarId;
    private Double posX;
    private Double posY;
    private String estado;
}
