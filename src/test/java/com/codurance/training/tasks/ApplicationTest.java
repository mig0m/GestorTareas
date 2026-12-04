package com.codurance.training.tasks;

import org.junit.Test;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;

public final class ApplicationTest {

    @Test
    public void debeCrearUnProyecto() {
        String salida = ejecutar("add project Trabajo\n" + "show\n" + "quit\n");
        assertThat(salida, containsString("Trabajo"));
    }

    @Test
    public void debeCrearUnaTarea() {
        String salida = ejecutar("add project Trabajo\n" + "add task Trabajo Preparar informe\n" + "show\n" + "quit\n");
        assertThat(salida, containsString("Preparar informe"));
    }

    @Test
    public void debeMarcarUnaTareaComoHecha() {
        String salida = ejecutar("add project Trabajo\n" + "add task Trabajo Preparar informe\n" + "check 1\n" + "show\n" + "quit\n");
        assertThat(salida, containsString("[x]"));
    }

    @Test
    public void debeMarcarUnaTareaComoPendiente() {
        String salida = ejecutar("add project Trabajo\n" + "add task Trabajo Preparar informe\n" + "check 1\n" + "uncheck 1\n" + "show\n" + "quit\n");
        assertThat(salida, containsString("[ ]"));
    }

    private String ejecutar(String comandos) {
        StringWriter salida = new StringWriter();
        TaskList aplicacion = new TaskList(new BufferedReader(new StringReader(comandos)), new PrintWriter(salida, true));
        aplicacion.run();
        return salida.toString();
    }
}