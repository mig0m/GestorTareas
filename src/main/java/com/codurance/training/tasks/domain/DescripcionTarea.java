package com.codurance.training.tasks.domain;

import java.util.Objects;

public final class DescripcionTarea {
    private final String valor;

    public DescripcionTarea(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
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
        if (!(otro instanceof DescripcionTarea)) {
            return false;
        }
        DescripcionTarea that = (DescripcionTarea) otro;
        return Objects.equals(valor, that.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
}