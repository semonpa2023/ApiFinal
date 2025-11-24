package com.cazadores.apics.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TriangulacionResponse {
    private Posicion posiblePosicionMuzan;
    private Double nivelConfianza;
    private String descripcion;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Posicion {
        private Double x;
        private Double y;
    }
}
