package com.cazadores.apics.infrastructure.persistence;

import com.cazadores.apics.domain.model.Mensaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MensajeRepository extends JpaRepository<Mensaje, Long> {
    List<Mensaje> findByPilarId(Long pilarId);
}
