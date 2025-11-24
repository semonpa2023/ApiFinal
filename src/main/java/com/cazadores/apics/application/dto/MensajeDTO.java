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
public class MensajeDTO {
    private Long id;
    private Long pilarId;
    private String contenidoFragmentado;
    private String contenidoReconstruido;
    private LocalDateTime timestamp;
}
