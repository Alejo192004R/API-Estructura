package com.eccomerce.auth.infraestructure.mapper;

import com.eccomerce.auth.domain.model.Tarea;
import com.eccomerce.auth.infraestructure.driver_adapters.jpa_repository.TareaData;
import org.springframework.stereotype.Component;

@Component
public class TareaMapper {

    public TareaData toTareaData(Tarea tarea) {
        TareaData data = new TareaData();
        data.setTareaId(tarea.getTareaId());
        data.setTitulo(tarea.getTitulo());
        data.setDescripcion(tarea.getDescripcion());
        data.setMateria(tarea.getMateria());
        data.setFechaEntrega(tarea.getFechaEntrega());
        data.setCompletada(tarea.getCompletada() != null ? tarea.getCompletada() : false);
        return data;
    }

    public Tarea toTarea(TareaData data) {
        return new Tarea(
                data.getTareaId(), data.getTitulo(), data.getDescripcion(),
                data.getMateria(), data.getFechaEntrega(), data.getCompletada()
        );
    }
}
