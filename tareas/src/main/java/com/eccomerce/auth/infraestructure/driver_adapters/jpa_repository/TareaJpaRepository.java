package com.eccomerce.auth.infraestructure.driver_adapters.jpa_repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TareaJpaRepository extends JpaRepository<TareaData, String> {
    List<TareaData> findByCompletadaFalse();
}
