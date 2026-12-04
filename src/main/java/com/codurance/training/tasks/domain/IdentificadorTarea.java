package com.codurance.training.tasks.domain;

import java.util.Objects;

public final class IdentificadorTarea {
    private final String valor;

    public IdentificadorTarea(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El identificador no puede estar vacío.");
        }
        this.valor = valor;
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
        if (!(otro instanceof IdentificadorTarea)) {
            return false;
        }
        IdentificadorTarea that = (IdentificadorTarea) otro;
        return Objects.equals(valor, that.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
}