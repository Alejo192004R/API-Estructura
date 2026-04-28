package com.eccomerce.auth.infraestructure.driver_adapters.jpa_repository;

import jakarta.persistence.*;

@Entity
@Table(name = "tareas")
public class TareaData {

    @Id
    @Column(name = "tarea_id", nullable = false)
    private String tareaId;

    @Column(name = "titulo", nullable = false)
    private String titulo;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "materia")
    private String materia;

    @Column(name = "fecha_entrega")
    private String fechaEntrega;

    @Column(name = "completada", nullable = false)
    private Boolean completada;

    public TareaData() {}

    public String  getTareaId()              { return tareaId; }
    public void    setTareaId(String v)      { this.tareaId = v; }
    public String  getTitulo()               { return titulo; }
    public void    setTitulo(String v)       { this.titulo = v; }
    public String  getDescripcion()          { return descripcion; }
    public void    setDescripcion(String v)  { this.descripcion = v; }
    public String  getMateria()              { return materia; }
    public void    setMateria(String v)      { this.materia = v; }
    public String  getFechaEntrega()         { return fechaEntrega; }
    public void    setFechaEntrega(String v) { this.fechaEntrega = v; }
    public Boolean getCompletada()           { return completada; }
    public void    setCompletada(Boolean v)  { this.completada = v; }
}
