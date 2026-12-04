package com.codurance.training.tasks.domain;

import java.util.Objects;

public final class NombreProyecto {
    private final String valor;

    public NombreProyecto(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del proyecto no puede estar vacío.");
        }
        this.valor = valor.trim();
    }

    @Override
    public String toString() {
        return valor;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (!(otro instanceof NombreProyecto)) {
            return false;
        }
        NombreProyecto that = (NombreProyecto) otro;
        return Objects.equals(valor, that.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
}