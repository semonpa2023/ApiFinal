package com.cazadores.apics.application.service;

import com.cazadores.apics.application.dto.MensajeDTO;
import com.cazadores.apics.application.dto.CrearMensajeRequest;
import com.cazadores.apics.application.dto.ReconstruirMensajeRequest;
import com.cazadores.apics.domain.model.Mensaje;
import com.cazadores.apics.infrastructure.persistence.MensajeRepository;
import com.cazadores.apics.infrastructure.exception.MensajeNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class MensajeService {
    
    private final MensajeRepository mensajeRepository;
    
    public MensajeService(MensajeRepository mensajeRepository) {
        this.mensajeRepository = mensajeRepository;
    }
    
    public MensajeDTO crearMensaje(CrearMensajeRequest request) {
        if (request.getPilarId() == null || request.getContenidoFragmentado() == null) {
            throw new IllegalArgumentException("El ID del Pilar y el contenido fragmentado son requeridos");
        }
        
        Mensaje mensaje = Mensaje.builder()
            .pilarId(request.getPilarId())
            .contenidoFragmentado(request.getContenidoFragmentado())
            .build();
        
        Mensaje creado = mensajeRepository.save(mensaje);
        return mapToMensajeDTO(creado);
    }
    
    public MensajeDTO reconstruirMensaje(Long id, ReconstruirMensajeRequest request) {
        Mensaje mensaje = mensajeRepository.findById(id)
            .orElseThrow(() -> new MensajeNotFoundException("No existe mensaje con el ID: " + id));
        
        if (request.getContenidoReconstruido() == null || request.getContenidoReconstruido().isEmpty()) {
            throw new IllegalArgumentException("El contenido reconstruido no puede estar vacío");
        }
        
        mensaje.setContenidoReconstruido(request.getContenidoReconstruido());
        Mensaje actualizado = mensajeRepository.save(mensaje);
        return mapToMensajeDTO(actualizado);
    }
    
    public List<MensajeDTO> obtenerMensajesPorPilar(Long pilarId) {
        return mensajeRepository.findByPilarId(pilarId).stream()
            .map(this::mapToMensajeDTO)
            .collect(Collectors.toList());
    }
    
    public MensajeDTO obtenerMensajePorId(Long id) {
        Mensaje mensaje = mensajeRepository.findById(id)
            .orElseThrow(() -> new MensajeNotFoundException("No existe mensaje con el ID: " + id));
        return mapToMensajeDTO(mensaje);
    }
    
    private MensajeDTO mapToMensajeDTO(Mensaje mensaje) {
        return MensajeDTO.builder()
            .id(mensaje.getId())
            .pilarId(mensaje.getPilarId())
            .contenidoFragmentado(mensaje.getContenidoFragmentado())
            .contenidoReconstruido(mensaje.getContenidoReconstruido())
            .timestamp(mensaje.getTimestamp())
            .build();
    }
}
