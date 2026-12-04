package com.codurance.training.tasks.application;
import com.codurance.training.tasks.domain.*;

public final class GestorTareas {
    private final RepositorioProyectos repositorio;
    private final GeneradorIdentificadores generador;

    public GestorTareas(
            RepositorioProyectos repositorio,
            GeneradorIdentificadores generador
    ) {
        this.repositorio = repositorio;
        this.generador = generador;
    }

    public void crearProyecto(NombreProyecto nombre) {
        if (repositorio.buscar(nombre) != null) {
            throw new IllegalArgumentException("Ya existe un proyecto con ese nombre.");
        }

        repositorio.guardar(new Proyecto(nombre));
    }

    public void agregarTarea(
            NombreProyecto nombreProyecto,
            DescripcionTarea descripcion
    ) {
        agregarTarea(
                nombreProyecto,
                generador.siguiente(),
                descripcion
        );
    }

    public void agregarTarea(
            NombreProyecto nombreProyecto,
            IdentificadorTarea identificador,
            DescripcionTarea descripcion
    ) {
        Proyecto proyecto = buscarProyecto(nombreProyecto);

        if (buscarTarea(identificador) != null) {
            throw new IllegalArgumentException(
                    "Ya existe una tarea con ese identificador."
            );
        }

        proyecto.agregar(new Tarea(identificador, descripcion));
    }

    public void marcarHecha(IdentificadorTarea identificador) {
        buscarTareaObligatoria(identificador).marcarHecha();
    }

    public void marcarPendiente(IdentificadorTarea identificador) {
        buscarTareaObligatoria(identificador).marcarPendiente();
    }

    public Tarea buscarTarea(IdentificadorTarea identificador) {
        for (Proyecto proyecto : repositorio.todos()) {
            Tarea tarea = proyecto.buscarTarea(identificador);

            if (tarea != null) {
                return tarea;
            }
        }

        return null;
    }

    public Tareas todasLasTareas() {
        return repositorio.todos().todasLasTareas();
    }

    public Proyectos proyectos() {
        return repositorio.todos();
    }

    private Proyecto buscarProyecto(NombreProyecto nombre) {
        Proyecto proyecto = repositorio.buscar(nombre);

        if (proyecto == null) {
            throw new IllegalArgumentException(
                    "Could not find a project with the name \"" + nombre + "\"."
            );
        }

        return proyecto;
    }

    private Tarea buscarTareaObligatoria(IdentificadorTarea identificador) {
        Tarea tarea = buscarTarea(identificador);

        if (tarea == null) {
            throw new IllegalArgumentException(
                    "Could not find a task with an ID of " + identificador + "."
            );
        }

        return tarea;
    }

    public void asignarPlazo(IdentificadorTarea identificador, Fecha fecha) {
        buscarTareaObligatoria(identificador).asignarPlazo(fecha);
    }
    public void quitarPlazo(IdentificadorTarea identificador) {
        buscarTareaObligatoria(identificador).quitarPlazo();
    }

    public Tareas tareasPendientesDe(Fecha fecha) {
        return repositorio.todos().todasLasTareas().pendientesConPlazo(fecha);
    }

    public void eliminarTarea(IdentificadorTarea identificador) {
        for (Proyecto proyecto : repositorio.todos()) {
            if (proyecto.buscarTarea(identificador) != null) {
                proyecto.eliminarTarea(identificador);
                return;
            }
        }

        throw new IllegalArgumentException(
                "Could not find a task with an ID of " + identificador + "."
        );
    }
}