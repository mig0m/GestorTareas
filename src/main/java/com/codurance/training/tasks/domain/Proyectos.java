package com.codurance.training.tasks.domain;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class Proyectos implements Iterable<Proyecto> {
    private final List<Proyecto> elementos;

    public Proyectos() {
        elementos = new ArrayList<>();
    }

    public Proyectos(Proyectos otros) {
        elementos = new ArrayList<>();
        for (Proyecto proyecto : otros) {
            elementos.add(proyecto);
        }
    }

    public void agregar(Proyecto proyecto) {
        elementos.add(proyecto);
    }

    public Proyecto buscar(NombreProyecto nombre) {
        for (Proyecto proyecto : elementos) {
            if (proyecto.nombre().equals(nombre)) {
                return proyecto;
            }
        }
        return null;
    }

    public Tareas todasLasTareas() {
        Tareas resultado = new Tareas();

        for (Proyecto proyecto : elementos) {
            for (Tarea tarea : proyecto.tareas()) {
                resultado.agregar(tarea);
            }
        }

        return resultado;
    }

    @Override
    public Iterator<Proyecto> iterator() {
        return new ArrayList<>(elementos).iterator();
    }
}