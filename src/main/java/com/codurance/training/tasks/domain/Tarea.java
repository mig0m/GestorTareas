package com.codurance.training.tasks.domain;

public final class Tarea {
    private final IdentificadorTarea identificador;
    private final DescripcionTarea descripcion;
    private EstadoTarea estado;

    public Tarea(
            IdentificadorTarea identificador,
            DescripcionTarea descripcion
    ) {
        if (identificador == null || descripcion == null) {
            throw new IllegalArgumentException("Los datos de la tarea son obligatorios.");
        }

        this.identificador = identificador;
        this.descripcion = descripcion;
        this.estado = EstadoTarea.PENDIENTE;
    }

    public IdentificadorTarea identificador() {
        return identificador;
    }

    public DescripcionTarea descripcion() {
        return descripcion;
    }

    public EstadoTarea estado() {
        return estado;
    }

    public void marcarHecha() {
        estado = EstadoTarea.HECHA;
    }

    public void marcarPendiente() {
        estado = EstadoTarea.PENDIENTE;
    }
}