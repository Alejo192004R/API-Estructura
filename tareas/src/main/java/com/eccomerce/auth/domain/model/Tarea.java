package com.eccomerce.auth.domain.model;

public class Tarea {
    private String tareaId;
    private String titulo;
    private String descripcion;
    private String materia;
    private String fechaEntrega;
    private Boolean completada;

    public Tarea() {}

    public Tarea(String tareaId, String titulo, String descripcion,
                 String materia, String fechaEntrega, Boolean completada) {
        this.tareaId = tareaId;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.materia = materia;
        this.fechaEntrega = fechaEntrega;
        this.completada = completada;
    }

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
