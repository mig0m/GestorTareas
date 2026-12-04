package com.codurance.training.tasks.domain;

import java.util.Objects;
import java.util.regex.Pattern;

public final class IdentificadorTarea {
    private static final Pattern FORMATO = Pattern.compile("[a-zA-Z0-9]+");

    private final String valor;

    public IdentificadorTarea(String valor) {
        if (valor == null || !FORMATO.matcher(valor).matches()) {
            throw new IllegalArgumentException(
                    "El identificador debe contener solamente letras y números."
            );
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