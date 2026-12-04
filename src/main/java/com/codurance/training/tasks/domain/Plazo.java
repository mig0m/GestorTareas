package com.codurance.training.tasks.domain;

public final class Plazo {
    private final Fecha fecha;

    private Plazo(Fecha fecha) {
        this.fecha = fecha;
    }

    public static Plazo sinAsignar() {
        return new Plazo(null);
    }

    public static Plazo conFecha(Fecha fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha límite no puede ser nula.");
        }
        return new Plazo(fecha);
    }

    public Fecha fecha() {
        return fecha;
    }

    public Coincidencia coincideCon(Fecha otraFecha) {
        if (fecha != null && fecha.equals(otraFecha)) {
            return Coincidencia.SI;
        }
        return Coincidencia.NO;
    }

    @Override
    public String toString() {
        return fecha == null ? "Sin plazo" : fecha.toString();
    }
}