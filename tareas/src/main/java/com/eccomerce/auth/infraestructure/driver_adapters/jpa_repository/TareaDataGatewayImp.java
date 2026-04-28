package com.eccomerce.auth.infraestructure.driver_adapters.jpa_repository;

import com.eccomerce.auth.domain.model.Tarea;
import com.eccomerce.auth.domain.model.gateway.TareaGateway;
import com.eccomerce.auth.infraestructure.mapper.TareaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class TareaDataGatewayImp implements TareaGateway {

    private final TareaJpaRepository tareaJpaRepository;
    private final TareaMapper tareaMapper;

    @Override
    public Tarea saveTarea(Tarea tarea) {
        return tareaMapper.toTarea(tareaJpaRepository.save(tareaMapper.toTareaData(tarea)));
    }

    @Override
    public Tarea getTareaById(String tareaId) {
        TareaData data = tareaJpaRepository.findById(tareaId)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada: " + tareaId));
        return tareaMapper.toTarea(data);
    }

    @Override
    public List<Tarea> getAllTareas() {
        return tareaJpaRepository.findAll().stream()
                .map(tareaMapper::toTarea).collect(Collectors.toList());
    }

    @Override
    public List<Tarea> getTareasPendientes() {
        return tareaJpaRepository.findByCompletadaFalse().stream()
                .map(tareaMapper::toTarea).collect(Collectors.toList());
    }

    @Override
    public Tarea completarTarea(String tareaId) {
        TareaData data = tareaJpaRepository.findById(tareaId)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada: " + tareaId));
        data.setCompletada(true);
        return tareaMapper.toTarea(tareaJpaRepository.save(data));
    }

    @Override
    public void deleteTareaById(String tareaId) {
        tareaJpaRepository.deleteById(tareaId);
    }
}
