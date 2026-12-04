package com.codurance.training.tasks.domain;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class Tareas implements Iterable<Tarea> {
    private final List<Tarea> elementos;

    public Tareas() {
        elementos = new ArrayList<>();
    }

    public Tareas(Tareas otras) {
        elementos = new ArrayList<>();
        for (Tarea tarea : otras) {
            elementos.add(tarea);
        }
    }

    public void agregar(Tarea tarea) {
        elementos.add(tarea);
    }

    public Tarea buscar(IdentificadorTarea identificador) {
        for (Tarea tarea : elementos) {
            if (tarea.identificador().equals(identificador)) {
                return tarea;
            }
        }
        return null;
    }

    public Tareas pendientesConPlazo(Fecha fecha) {
        Tareas resultado = new Tareas();

        for (Tarea tarea : elementos) {
            if (tarea.estado() == EstadoTarea.PENDIENTE
                    && tarea.plazo().coincideCon(fecha) == Coincidencia.SI) {
                resultado.agregar(tarea);
            }
        }

        return resultado;
    }

    public void eliminar(IdentificadorTarea identificador) {
        elementos.removeIf(
                tarea -> tarea.identificador().equals(identificador)
        );
    }

    @Override
    public Iterator<Tarea> iterator() {
        return new ArrayList<>(elementos).iterator();
    }
}