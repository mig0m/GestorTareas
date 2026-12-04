package com.codurance.training.tasks;

import com.codurance.training.tasks.domain.Coincidencia;
import com.codurance.training.tasks.domain.Fecha;
import com.codurance.training.tasks.domain.Plazo;
import org.junit.Test;

import java.time.LocalDate;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class PlazoTest {

    @Test
    public void debeCoincidirConLaFechaAsignada() {
        Fecha fecha = new Fecha(LocalDate.of(2026, 12, 20));
        Plazo plazo = Plazo.conFecha(fecha);

        assertThat(plazo.coincideCon(fecha), is(Coincidencia.SI));
    }

    @Test
    public void noDebeCoincidirConOtraFecha() {
        Fecha fecha = new Fecha(LocalDate.of(2026, 12, 20));
        Fecha otraFecha = new Fecha(LocalDate.of(2026, 12, 21));
        Plazo plazo = Plazo.conFecha(fecha);

        assertThat(plazo.coincideCon(otraFecha), is(Coincidencia.NO));
    }

    @Test
    public void unPlazoSinAsignarNoCoincideConUnaFecha() {
        Fecha fecha = new Fecha(LocalDate.of(2026, 12, 20));

        assertThat(
                Plazo.sinAsignar().coincideCon(fecha),
                is(Coincidencia.NO)
        );
    }
}