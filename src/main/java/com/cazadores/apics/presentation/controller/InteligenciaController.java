package com.cazadores.apics.presentation.controller;

import com.cazadores.apics.application.dto.TriangulacionResponse;
import com.cazadores.apics.application.service.InteligenciaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inteligencia")
@CrossOrigin(origins = "*")
public class InteligenciaController {
    
    private final InteligenciaService inteligenciaService;
    
    public InteligenciaController(InteligenciaService inteligenciaService) {
        this.inteligenciaService = inteligenciaService;
    }
    
    /**
     * GET /api/inteligencia/triangulacion
     * Endpoint 2: Obtener triangulación estimada del enemigo
     */
    @GetMapping("/triangulacion")
    public ResponseEntity<TriangulacionResponse> obtenerTriangulacion() {
        TriangulacionResponse response = inteligenciaService.calcularTriangulacion();
        return ResponseEntity.ok(response);
    }
}
