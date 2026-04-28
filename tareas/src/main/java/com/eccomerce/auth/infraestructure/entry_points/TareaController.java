package com.eccomerce.auth.infraestructure.entry_points;

import com.eccomerce.auth.domain.model.Tarea;
import com.eccomerce.auth.domain.usecase.TareaUseCase;
import com.eccomerce.auth.infraestructure.driver_adapters.jpa_repository.TareaData;
import com.eccomerce.auth.infraestructure.mapper.TareaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/academico/tarea")
@RequiredArgsConstructor
public class TareaController {

    private final TareaUseCase tareaUseCase;
    private final TareaMapper tareaMapper;

    @PostMapping("/save")
    public ResponseEntity<Tarea> saveTarea(@RequestBody TareaData tareaData) {
        Tarea saved = tareaUseCase.saveTarea(tareaMapper.toTarea(tareaData));
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Tarea>> getAllTareas() {
        return ResponseEntity.ok(tareaUseCase.getAllTareas());
    }

    @GetMapping("/pendientes")
    public ResponseEntity<List<Tarea>> getTareasPendientes() {
        return ResponseEntity.ok(tareaUseCase.getTareasPendientes());
    }

    @GetMapping("/get/{tareaId}")
    public ResponseEntity<Tarea> getTareaById(@PathVariable String tareaId) {
        Tarea tarea = tareaUseCase.getTareaById(tareaId);
        if (tarea.getTareaId() == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(tarea);
    }

    @PatchMapping("/completar/{tareaId}")
    public ResponseEntity<Tarea> completarTarea(@PathVariable String tareaId) {
        return ResponseEntity.ok(tareaUseCase.completarTarea(tareaId));
    }

    @DeleteMapping("/delete/{tareaId}")
    public ResponseEntity<Map<String, String>> deleteTarea(@PathVariable String tareaId) {
        tareaUseCase.deleteTarea(tareaId);
        return ResponseEntity.ok(Map.of("mensaje", "Tarea " + tareaId + " eliminada correctamente"));
    }
}
