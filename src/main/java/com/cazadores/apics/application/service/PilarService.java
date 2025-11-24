package com.cazadores.apics.application.service;

import com.cazadores.apics.application.dto.PilarDTO;
import com.cazadores.apics.application.dto.ActualizarPosicionRequest;
import com.cazadores.apics.domain.model.Pilar;
import com.cazadores.apics.infrastructure.persistence.PilarRepository;
import com.cazadores.apics.infrastructure.exception.PilarNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PilarService {
    
    private final PilarRepository pilarRepository;
    
    public PilarService(PilarRepository pilarRepository) {
        this.pilarRepository = pilarRepository;
    }
    
    public PilarDTO obtenerPilarPorId(Long id) {
        Pilar pilar = pilarRepository.findById(id)
            .orElseThrow(() -> new PilarNotFoundException("No existe un Pilar con el ID: " + id));
        return mapToPilarDTO(pilar);
    }
    
    public List<PilarDTO> obtenerTodosPilares() {
        return pilarRepository.findAll().stream()
            .map(this::mapToPilarDTO)
            .collect(Collectors.toList());
    }
    
    public PilarDTO actualizarPosicion(ActualizarPosicionRequest request) {
        if (request.getPilarId() == null) {
            throw new IllegalArgumentException("El ID del Pilar no puede ser nulo");
        }
        
        Pilar pilar = pilarRepository.findById(request.getPilarId())
            .orElseThrow(() -> new PilarNotFoundException("El Pilar no existe"));
        
        pilar.setPosX(request.getPosX());
        pilar.setPosY(request.getPosY());
        pilar.setEstado(request.getEstado());
        
        Pilar actualizado = pilarRepository.save(pilar);
        return mapToPilarDTO(actualizado);
    }
    
    public PilarDTO crearPilar(PilarDTO pilarDTO) {
        Pilar pilar = new Pilar();
        pilar.setNombre(pilarDTO.getNombre());
        pilar.setPosX(pilarDTO.getPosX());
        pilar.setPosY(pilarDTO.getPosY());
        pilar.setEstado(pilarDTO.getEstado());
        
        Pilar creado = pilarRepository.save(pilar);
        return mapToPilarDTO(creado);
    }
    
    private PilarDTO mapToPilarDTO(Pilar pilar) {
        return PilarDTO.builder()
            .id(pilar.getId())
            .nombre(pilar.getNombre())
            .posX(pilar.getPosX())
            .posY(pilar.getPosY())
            .estado(pilar.getEstado())
            .createdAt(pilar.getCreatedAt())
            .updatedAt(pilar.getUpdatedAt())
            .build();
    }
}
