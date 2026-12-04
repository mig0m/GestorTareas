package com.codurance.training.tasks;

import org.junit.Test;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;

public final class ApplicationTest {
    @Test
    public void debeCrearUnProyectoYUnaTarea() {
        String salida = ejecutar("add project Trabajo\n" + "add task Trabajo Preparar informe\n" + "view by project\n" + "quit\n");
        assertThat(salida, containsString("Trabajo"));
        assertThat(salida, containsString("Preparar informe"));
    }
    @Test
    public void debePermitirUnIdentificadorPersonalizado() {
        String salida = ejecutar("add project Trabajo\n" + "add task Trabajo --id TAREA25 Preparar informe\n" + "view by project\n" + "quit\n");
        assertThat(salida, containsString("TAREA25"));
    }
    @Test
    public void debeMostrarLasTareasQueVencenHoy() {
        String hoy = java.time.LocalDate.now().toString();
        String salida = ejecutar("add project Trabajo\n" + "add task Trabajo Preparar informe\n" + "deadline 1 " + hoy + "\n" + "today\n" + "quit\n");
        assertThat(salida, containsString("Preparar informe"));
    }
    @Test
    public void debeEliminarUnaTarea() {
        String salida = ejecutar("add project Trabajo\n" + "add task Trabajo Preparar informe\n" + "delete 1\n" + "view by project\n" + "quit\n");
        assertThat(salida, not(containsString("Preparar informe")));
    }
    @Test
    public void debeMarcarUnaTareaComoHecha() {
        String salida = ejecutar("add project Trabajo\n" + "add task Trabajo Preparar informe\n" + "check 1\n" + "view by project\n" + "quit\n");
        assertThat(salida, containsString("[x]"));
    }
    @Test
    public void debeMostrarLasTareasPorFecha() {
        String salida = ejecutar("add project Trabajo\n" + "add task Trabajo Preparar informe\n" + "view by date\n" + "quit\n");
        assertThat(salida, containsString("Preparar informe"));
        assertThat(salida, containsString("fecha:"));
    }
    @Test
    public void debeMostrarLasTareasPorPlazo() {
        String salida = ejecutar("add project Trabajo\n" + "add task Trabajo Preparar informe\n" + "deadline 1 2026-12-20\n" + "view by deadline\n" + "quit\n");
        assertThat(salida, containsString("2026-12-20"));
    }
    private String ejecutar(String comandos) {
        StringWriter salida = new StringWriter();
        TaskList aplicacion = new TaskList(new BufferedReader(new StringReader(comandos)), new PrintWriter(salida, true));
        aplicacion.run();
        return salida.toString();
    }
}