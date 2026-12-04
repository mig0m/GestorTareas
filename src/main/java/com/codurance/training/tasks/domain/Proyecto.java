package com.codurance.training.tasks.domain;

public final class Proyecto {
    private final NombreProyecto nombre;
    private final Tareas tareas;

    public Proyecto(NombreProyecto nombre) {
        if (nombre == null) {
            throw new IllegalArgumentException("El nombre del proyecto es obligatorio.");
        }

        this.nombre = nombre;
        this.tareas = new Tareas();
    }

    public NombreProyecto nombre() {
        return nombre;
    }

    public Tareas tareas() {
        return new Tareas(tareas);
    }

    public void agregar(Tarea tarea) {
        tareas.agregar(tarea);
    }

    public Tarea buscarTarea(IdentificadorTarea identificador) {
        return tareas.buscar(identificador);
    }

    public void eliminarTarea(IdentificadorTarea identificador) {
        tareas.eliminar(identificador);
    }
}