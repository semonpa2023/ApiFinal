package com.cazadores.apics.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "mensajes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Mensaje {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "pilar_id", nullable = false)
    private Long pilarId;
    
    @Column(name = "contenido_fragmentado", nullable = false, columnDefinition = "TEXT")
    private String contenidoFragmentado;
    
    @Column(name = "contenido_reconstruido", columnDefinition = "TEXT")
    private String contenidoReconstruido;
    
    @Column(name = "timestamp", nullable = false, updatable = false)
    private LocalDateTime timestamp;
    
    @PrePersist
    protected void onCreate() {
        if (timestamp == null) {
            timestamp = LocalDateTime.now();
        }
    }
}
