package com.cazadores.apics.infrastructure.persistence;

import com.cazadores.apics.domain.model.Pilar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PilarRepository extends JpaRepository<Pilar, Long> {
    Optional<Pilar> findByNombre(String nombre);
}
