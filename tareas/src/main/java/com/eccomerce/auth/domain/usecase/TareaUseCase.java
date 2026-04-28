package com.eccomerce.auth.domain.usecase;

import com.eccomerce.auth.domain.model.Tarea;
import com.eccomerce.auth.domain.model.gateway.TareaGateway;
import java.util.List;

public class TareaUseCase {

    private final TareaGateway tareaGateway;

    public TareaUseCase(TareaGateway tareaGateway) {
        this.tareaGateway = tareaGateway;
    }

    public Tarea saveTarea(Tarea tarea) {
        if (tarea.getTitulo() == null || tarea.getTitulo().isBlank())
            throw new IllegalArgumentException("El titulo de la tarea no puede estar vacio");
        if (tarea.getTareaId() == null || tarea.getTareaId().isBlank())
            throw new IllegalArgumentException("El id de la tarea es obligatorio");
        tarea.setCompletada(false);
        return tareaGateway.saveTarea(tarea);
    }

    public List<Tarea> getAllTareas() {
        return tareaGateway.getAllTareas();
    }

    public List<Tarea> getTareasPendientes() {
        return tareaGateway.getTareasPendientes();
    }

    public Tarea getTareaById(String tareaId) {
        try {
            return tareaGateway.getTareaById(tareaId);
        } catch (Exception e) {
            return new Tarea();
        }
    }

    public Tarea completarTarea(String tareaId) {
        Tarea tarea = tareaGateway.getTareaById(tareaId);
        if (tarea == null || tarea.getTareaId() == null)
            throw new RuntimeException("No existe una tarea con el id: " + tareaId);
        if (Boolean.TRUE.equals(tarea.getCompletada()))
            throw new RuntimeException("La tarea ya esta completada: " + tareaId);
        return tareaGateway.completarTarea(tareaId);
    }

    public void deleteTarea(String tareaId) {
        Tarea tarea = tareaGateway.getTareaById(tareaId);
        if (tarea == null || tarea.getTareaId() == null)
            throw new RuntimeException("No existe una tarea con el id: " + tareaId);
        tareaGateway.deleteTareaById(tareaId);
    }
}
