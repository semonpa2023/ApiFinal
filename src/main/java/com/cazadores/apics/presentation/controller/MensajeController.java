package com.cazadores.apics.presentation.controller;

import com.cazadores.apics.application.dto.MensajeDTO;
import com.cazadores.apics.application.dto.CrearMensajeRequest;
import com.cazadores.apics.application.dto.ReconstruirMensajeRequest;
import com.cazadores.apics.application.service.MensajeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mensajes")
@CrossOrigin(origins = "*")
public class MensajeController {
    
    private final MensajeService mensajeService;
    
    public MensajeController(MensajeService mensajeService) {
        this.mensajeService = mensajeService;
    }
    
    /**
     * POST /api/mensajes
     * Endpoint 4: Registrar mensaje táctico fragmentado
     */
    @PostMapping
    public ResponseEntity<MensajeDTO> crearMensaje(@RequestBody CrearMensajeRequest request) {
        MensajeDTO mensaje = mensajeService.crearMensaje(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(mensaje);
    }
    
    /**
     * PUT /api/mensajes/{id}/reconstruir
     * Endpoint 5: Reconstruir un mensaje táctico
     */
    @PutMapping("/{id}/reconstruir")
    public ResponseEntity<MensajeDTO> reconstruirMensaje(
            @PathVariable Long id,
            @RequestBody ReconstruirMensajeRequest request) {
        MensajeDTO mensaje = mensajeService.reconstruirMensaje(id, request);
        return ResponseEntity.ok(mensaje);
    }
    
    /**
     * GET /api/mensajes/{id}
     * Endpoint adicional: Obtener un mensaje por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<MensajeDTO> obtenerMensajePorId(@PathVariable Long id) {
        MensajeDTO mensaje = mensajeService.obtenerMensajePorId(id);
        return ResponseEntity.ok(mensaje);
    }
}
