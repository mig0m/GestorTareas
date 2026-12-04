package com.codurance.training.tasks.infrastructure;

import com.codurance.training.tasks.application.RepositorioProyectos;
import com.codurance.training.tasks.domain.NombreProyecto;
import com.codurance.training.tasks.domain.Proyecto;
import com.codurance.training.tasks.domain.Proyectos;

public final class RepositorioProyectosEnMemoria implements RepositorioProyectos {
    private final Proyectos proyectos = new Proyectos();

    @Override
    public void guardar(Proyecto proyecto) {
        proyectos.agregar(proyecto);
    }

    @Override
    public Proyecto buscar(NombreProyecto nombre) {
        return proyectos.buscar(nombre);
    }

    @Override
    public Proyectos todos() {
        return new Proyectos(proyectos);
    }
}