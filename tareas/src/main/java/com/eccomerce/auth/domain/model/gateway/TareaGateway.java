package com.eccomerce.auth.domain.model.gateway;

import com.eccomerce.auth.domain.model.Tarea;
import java.util.List;

public interface TareaGateway {
    Tarea saveTarea(Tarea tarea);
    Tarea getTareaById(String tareaId);
    List<Tarea> getAllTareas();
    List<Tarea> getTareasPendientes();
    Tarea completarTarea(String tareaId);
    void deleteTareaById(String tareaId);
}
