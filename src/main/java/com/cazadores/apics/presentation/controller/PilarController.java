package com.cazadores.apics.presentation.controller;

import com.cazadores.apics.application.dto.PilarDTO;
import com.cazadores.apics.application.dto.ActualizarPosicionRequest;
import com.cazadores.apics.application.dto.ActualizarPosicionResponse;
import com.cazadores.apics.application.service.PilarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pilares")
@CrossOrigin(origins = "*")
public class PilarController {
    
    private final PilarService pilarService;
    
    public PilarController(PilarService pilarService) {
        this.pilarService = pilarService;
    }
    
    /**
     * GET /api/pilares/{id}
     * Endpoint 1: Consultar información completa de un Pilar
     */
    @GetMapping("/{id}")
    public ResponseEntity<PilarDTO> obtenerPilarPorId(@PathVariable Long id) {
        PilarDTO pilar = pilarService.obtenerPilarPorId(id);
        return ResponseEntity.ok(pilar);
    }
    
    /**
     * GET /api/pilares
     * Endpoint adicional: Obtener todos los Pilares
     */
    @GetMapping
    public ResponseEntity<List<PilarDTO>> obtenerTodosPilares() {
        List<PilarDTO> pilares = pilarService.obtenerTodosPilares();
        return ResponseEntity.ok(pilares);
    }
    
    /**
     * POST /api/pilares
     * Endpoint 2: Crear un nuevo Pilar
     */
    @PostMapping
    public ResponseEntity<PilarDTO> crearPilar(@RequestBody PilarDTO pilarDTO) {
        PilarDTO pilarCreado = pilarService.crearPilar(pilarDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(pilarCreado);
    }

    /**
     * POST /api/pilares/actualizar-posicion
     * Endpoint 3: Registrar o actualizar la posición de un Pilar
     */
    @PostMapping("/actualizar-posicion")
    public ResponseEntity<ActualizarPosicionResponse> actualizarPosicion(
            @RequestBody ActualizarPosicionRequest request) {
        PilarDTO pilar = pilarService.actualizarPosicion(request);
        ActualizarPosicionResponse response = ActualizarPosicionResponse.builder()
            .mensaje("Posición actualizada exitosamente.")
            .pilar(pilar)
            .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
