package com.cazadores.apics.application.service;

import com.cazadores.apics.application.dto.TriangulacionResponse;
import com.cazadores.apics.domain.model.Pilar;
import com.cazadores.apics.infrastructure.persistence.PilarRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InteligenciaService {
    
    private final PilarRepository pilarRepository;
    
    public InteligenciaService(PilarRepository pilarRepository) {
        this.pilarRepository = pilarRepository;
    }
    
    public TriangulacionResponse calcularTriangulacion() {
        List<Pilar> pilares = pilarRepository.findAll();
        
        if (pilares.isEmpty()) {
            return TriangulacionResponse.builder()
                .posiblePosicionMuzan(TriangulacionResponse.Posicion.builder()
                    .x(0.0)
                    .y(0.0)
                    .build())
                .nivelConfianza(0.0)
                .descripcion("No hay suficientes datos de Pilares para calcular triangulación")
                .build();
        }
        
        // Calcular promedio ponderado de posiciones
        double sumaPosX = 0;
        double sumaPosY = 0;
        double sumaConfianza = 0;
        
        for (Pilar pilar : pilares) {
            sumaPosX += pilar.getPosX();
            sumaPosY += pilar.getPosY();
            
            // Aumentar confianza si el pilar está combatiendo
            if ("Combatiendo".equalsIgnoreCase(pilar.getEstado())) {
                sumaConfianza += 0.3;
            } else if ("Herido".equalsIgnoreCase(pilar.getEstado())) {
                sumaConfianza += 0.2;
            } else {
                sumaConfianza += 0.15;
            }
        }
        
        double promedioPosX = sumaPosX / pilares.size();
        double promedioPosY = sumaPosY / pilares.size();
        double nivelConfianza = Math.min(sumaConfianza / pilares.size(), 1.0);
        
        String descripcion;
        if (nivelConfianza > 0.7) {
            descripcion = "Probabilidad alta de presencia demoníaca en las coordenadas dadas.";
        } else if (nivelConfianza > 0.4) {
            descripcion = "Probabilidad moderada de presencia demoníaca.";
        } else {
            descripcion = "Probabilidad baja. Requiere confirmación adicional.";
        }
        
        return TriangulacionResponse.builder()
            .posiblePosicionMuzan(TriangulacionResponse.Posicion.builder()
                .x(Math.round(promedioPosX * 100.0) / 100.0)
                .y(Math.round(promedioPosY * 100.0) / 100.0)
                .build())
            .nivelConfianza(Math.round(nivelConfianza * 100.0) / 100.0)
            .descripcion(descripcion)
            .build();
    }
}
