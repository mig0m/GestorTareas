package com.codurance.training.tasks;

import com.codurance.training.tasks.domain.IdentificadorTarea;
import org.junit.Test;

public final class IdentificadorTareaTest {

    @Test
    public void aceptaIdentificadoresAlfanumericos() {
        new IdentificadorTarea("TAREA25");
        new IdentificadorTarea("abc123");
        new IdentificadorTarea("123");
    }

    @Test(expected = IllegalArgumentException.class)
    public void rechazaIdentificadoresConEspacios() {
        new IdentificadorTarea("TAREA 25");
    }

    @Test(expected = IllegalArgumentException.class)
    public void rechazaIdentificadoresConGuiones() {
        new IdentificadorTarea("TAREA-25");
    }

    @Test(expected = IllegalArgumentException.class)
    public void rechazaIdentificadoresVacios() {
        new IdentificadorTarea("");
    }
}