package com.codurance.training.tasks.domain;

import java.time.LocalDate;
import java.util.Objects;

public final class Fecha {
    private final LocalDate valor;

    public Fecha(LocalDate valor) {
        if (valor == null) {
            throw new IllegalArgumentException("La fecha no puede ser nula.");
        }
        this.valor = valor;
    }

    public LocalDate valor() {
        return valor;
    }

    @Override
    public String toString() {
        return valor.toString();
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (!(otro instanceof Fecha)) {
            return false;
        }
        Fecha fecha = (Fecha) otro;
        return Objects.equals(valor, fecha.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
}