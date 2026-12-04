package com.codurance.training.tasks;

import com.codurance.training.tasks.application.GestorTareas;
import com.codurance.training.tasks.domain.DescripcionTarea;
import com.codurance.training.tasks.domain.EstadoTarea;
import com.codurance.training.tasks.domain.Fecha;
import com.codurance.training.tasks.domain.IdentificadorTarea;
import com.codurance.training.tasks.domain.NombreProyecto;
import com.codurance.training.tasks.domain.Proyecto;
import com.codurance.training.tasks.domain.Tarea;
import com.codurance.training.tasks.domain.Tareas;
import com.codurance.training.tasks.infrastructure.GeneradorNumerico;
import com.codurance.training.tasks.infrastructure.RepositorioProyectosEnMemoria;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public final class TaskList {
    private static final String QUIT = "quit";

    private final BufferedReader in;
    private final PrintWriter out;
    private final GestorTareas gestor;

    public static void main(String[] args) {
        new TaskList().run();
    }

    public TaskList() {
        this(new BufferedReader(new InputStreamReader(System.in)), new PrintWriter(System.out, true));
    }

    public TaskList(BufferedReader in, PrintWriter out) {
        this.in = in;
        this.out = out;
        this.gestor = new GestorTareas(new RepositorioProyectosEnMemoria(), new GeneradorNumerico());
    }

    public void run() {
        while (true) {
            out.print("> ");
            out.flush();
            String command;
            try {
                command = in.readLine();
            } catch (IOException exception) {
                throw new IllegalStateException(exception);
            }
            if (command == null || command.equals(QUIT)) {
                out.flush();
                return;
            }
            execute(command.trim());
            out.flush();
        }
    }

    private void execute(String commandLine) {
        if (commandLine.isEmpty()) {
            return;
        }
        String[] partes = commandLine.split("\\s+", 2);
        String comando = partes[0];
        String argumentos = partes.length > 1 ? partes[1] : "";
        try {
            switch (comando) {
                case "add":
                    agregar(argumentos);
                    break;
                case "check":
                    gestor.marcarHecha(new IdentificadorTarea(argumentos));
                    break;
                case "uncheck":
                    gestor.marcarPendiente(new IdentificadorTarea(argumentos));
                    break;
                case "deadline":
                    establecerPlazo(argumentos);
                    break;
                case "today":
                    mostrarTareasDeHoy();
                    break;
                case "delete":
                    gestor.eliminarTarea(new IdentificadorTarea(argumentos));
                    break;
                case "view":
                    ver(argumentos);
                    break;
                case "help":
                    ayuda();
                    break;
                default:
                    out.printf("I don't know what the command \"%s\" is.%n", comando);
                    break;
            }
        } catch (IllegalArgumentException exception) {
            out.println(exception.getMessage());
        }
    }

    private void agregar(String argumentos) {
        if (argumentos.startsWith("project ")) {
            String nombre = argumentos.substring("project ".length()).trim();
            gestor.crearProyecto(new NombreProyecto(nombre));
            return;
        }
        if (argumentos.startsWith("task ")) {
            agregarTarea(argumentos.substring("task ".length()).trim());
            return;
        }
        out.println("Unknown add command.");
    }

    private void agregarTarea(String argumentos) {
        int separador = argumentos.indexOf(' ');
        if (separador < 1) {
            out.println("Usage: add task <project> <description>");
            return;
        }
        String proyecto = argumentos.substring(0, separador);
        String descripcion = argumentos.substring(separador + 1).trim();
        if (descripcion.startsWith("--id ")) {
            String restoId = descripcion.substring("--id ".length()).trim();
            int separadorId = restoId.indexOf(' ');
            if (separadorId < 1) {
                out.println("Usage: add task <project> --id <ID> <description>");
                return;
            }
            String identificador = restoId.substring(0, separadorId);
            String texto = restoId.substring(separadorId + 1).trim();
            gestor.agregarTarea(new NombreProyecto(proyecto), new IdentificadorTarea(identificador), new DescripcionTarea(texto));
            return;
        }
        gestor.agregarTarea(new NombreProyecto(proyecto), new DescripcionTarea(descripcion));
    }

    private void establecerPlazo(String argumentos) {
        String[] partes = argumentos.split("\\s+");
        if (partes.length != 2) {
            out.println("Usage: deadline <ID> <YYYY-MM-DD|none>");
            return;
        }
        IdentificadorTarea identificador = new IdentificadorTarea(partes[0]);
        if (partes[1].equals("none")) {
            gestor.quitarPlazo(identificador);
            return;
        }
        try {
            Fecha fecha = new Fecha(LocalDate.parse(partes[1]));
            gestor.asignarPlazo(identificador, fecha);
        } catch (DateTimeParseException exception) {
            out.println("Invalid date. Use YYYY-MM-DD.");
        }
    }

    private void mostrarTareasDeHoy() {
        Fecha hoy = new Fecha(LocalDate.now());
        mostrarLista(gestor.tareasPendientesDe(hoy), false);
    }

    private void ver(String argumentos) {
        if (argumentos.equals("by date")) {
            mostrarLista(gestor.tareasPorFecha(), true);
        } else if (argumentos.equals("by deadline")) {
            mostrarLista(gestor.tareasPorPlazo(), true);
        } else if (argumentos.equals("by project")) {
            mostrarPorProyecto();
        } else {
            out.println("Usage: view by date, view by deadline or view by project.");
        }
    }

    private void mostrarPorProyecto() {
        for (Proyecto proyecto : gestor.proyectos()) {
            out.println(proyecto.nombre());
            mostrarLista(proyecto.tareas(), true);
            out.println();
        }
    }

    private void mostrarLista(Tareas tareas, boolean mostrarFechas) {
        for (Tarea tarea : tareas) {
            String marca = tarea.estado() == EstadoTarea.HECHA ? "x" : " ";
            out.printf("    [%s] %s: %s", marca, tarea.identificador(), tarea.descripcion());
            if (mostrarFechas) {
                out.printf(" (fecha: %s, plazo: %s)", tarea.fechaCreacion(), tarea.plazo());
            }
            out.println();
        }
    }

    private void ayuda() {
        out.println("Commands:");
        out.println("  add project <project name>");
        out.println("  add task <project name> <task description>");
        out.println("  add task <project name> --id <ID> <task description>");
        out.println("  check <task ID>");
        out.println("  uncheck <task ID>");
        out.println("  deadline <ID> <YYYY-MM-DD|none>");
        out.println("  today");
        out.println("  delete <ID>");
        out.println("  view by date");
        out.println("  view by deadline");
        out.println("  view by project");
        out.println("  help");
        out.println("  quit");
        out.println();
    }
}