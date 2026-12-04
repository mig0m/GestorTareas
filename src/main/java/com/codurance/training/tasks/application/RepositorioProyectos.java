package com.codurance.training.tasks.application;

import com.codurance.training.tasks.domain.NombreProyecto;
import com.codurance.training.tasks.domain.Proyecto;
import com.codurance.training.tasks.domain.Proyectos;

public interface RepositorioProyectos {
    void guardar(Proyecto proyecto);
    Proyecto buscar(NombreProyecto nombre);
    Proyectos todos();
}