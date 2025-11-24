package com.cazadores.apics.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PilarDTO {
    private Long id;
    private String nombre;
    private Double posX;
    private Double posY;
    private String estado;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
