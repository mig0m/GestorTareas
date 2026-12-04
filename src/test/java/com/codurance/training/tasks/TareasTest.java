package com.codurance.training.tasks;

import com.codurance.training.tasks.domain.DescripcionTarea;
import com.codurance.training.tasks.domain.Fecha;
import com.codurance.training.tasks.domain.IdentificadorTarea;
import com.codurance.training.tasks.domain.Tarea;
import com.codurance.training.tasks.domain.Tareas;
import org.junit.Test;

import java.time.LocalDate;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class TareasTest {

    @Test
    public void filtraLasTareasPendientesConPlazoEnLaFechaIndicada() {
        Fecha hoy = new Fecha(LocalDate.of(2026, 12, 4));
        Tarea tarea = new Tarea(
                new IdentificadorTarea("1"),
                new DescripcionTarea("Preparar informe")
        );
        tarea.asignarPlazo(hoy);

        Tareas tareas = new Tareas();
        tareas.agregar(tarea);

        Tareas resultado = tareas.pendientesConPlazo(hoy);

        assertThat(resultado.buscar(new IdentificadorTarea("1")) == null, is(false));
    }

    @Test
    public void noIncluyeTareasConPlazoEnOtraFecha() {
        Fecha hoy = new Fecha(LocalDate.of(2026, 12, 4));
        Fecha manana = new Fecha(LocalDate.of(2026, 12, 5));

        Tarea tarea = new Tarea(
                new IdentificadorTarea("1"),
                new DescripcionTarea("Preparar informe")
        );
        tarea.asignarPlazo(manana);

        Tareas tareas = new Tareas();
        tareas.agregar(tarea);

        Tareas resultado = tareas.pendientesConPlazo(hoy);

        assertThat(resultado.buscar(new IdentificadorTarea("1")), is((Tarea) null));
    }
}