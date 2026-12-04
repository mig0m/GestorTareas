package com.codurance.training.tasks.infrastructure;

import com.codurance.training.tasks.application.GeneradorIdentificadores;
import com.codurance.training.tasks.domain.IdentificadorTarea;

public final class GeneradorNumerico implements GeneradorIdentificadores {
    private long ultimoIdentificador;

    public GeneradorNumerico() {
        ultimoIdentificador = 0;
    }

    @Override
    public IdentificadorTarea siguiente() {
        ultimoIdentificador++;
        return new IdentificadorTarea(String.valueOf(ultimoIdentificador));
    }
}