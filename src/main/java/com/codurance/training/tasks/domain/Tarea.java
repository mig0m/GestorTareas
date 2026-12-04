package com.codurance.training.tasks.domain;

public final class Tarea {
    private final IdentificadorTarea identificador;
    private final DescripcionTarea descripcion;
    private final Fecha fechaCreacion;
    private EstadoTarea estado;
    private Plazo plazo;

    public Tarea(
            IdentificadorTarea identificador,
            DescripcionTarea descripcion,
            Fecha fechaCreacion
    ) {
        if (identificador == null || descripcion == null || fechaCreacion == null) {
            throw new IllegalArgumentException("Los datos de la tarea son obligatorios.");
        }

        this.identificador = identificador;
        this.descripcion = descripcion;
        this.fechaCreacion = fechaCreacion;
        this.estado = EstadoTarea.PENDIENTE;
        this.plazo = Plazo.sinAsignar();
    }

    public IdentificadorTarea identificador() {
        return identificador;
    }

    public DescripcionTarea descripcion() {
        return descripcion;
    }

    public Fecha fechaCreacion() {
        return fechaCreacion;
    }

    public EstadoTarea estado() {
        return estado;
    }

    public Plazo plazo() {
        return plazo;
    }

    public void marcarHecha() {
        estado = EstadoTarea.HECHA;
    }

    public void marcarPendiente() {
        estado = EstadoTarea.PENDIENTE;
    }

    public void asignarPlazo(Fecha fecha) {
        plazo = Plazo.conFecha(fecha);
    }

    public void quitarPlazo() {
        plazo = Plazo.sinAsignar();
    }
}