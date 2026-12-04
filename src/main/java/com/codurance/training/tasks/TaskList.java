package com.codurance.training.tasks;

import com.codurance.training.tasks.application.GestorTareas;
import com.codurance.training.tasks.domain.DescripcionTarea;
import com.codurance.training.tasks.domain.EstadoTarea;
import com.codurance.training.tasks.domain.IdentificadorTarea;
import com.codurance.training.tasks.domain.NombreProyecto;
import com.codurance.training.tasks.domain.Proyecto;
import com.codurance.training.tasks.domain.Tarea;
import com.codurance.training.tasks.infrastructure.GeneradorNumerico;
import com.codurance.training.tasks.infrastructure.RepositorioProyectosEnMemoria;
import com.codurance.training.tasks.domain.Fecha;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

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
                case "show":
                    mostrar();
                    break;
                case "check":
                    gestor.marcarHecha(new IdentificadorTarea(argumentos));
                    break;
                case "uncheck":
                    gestor.marcarPendiente(new IdentificadorTarea(argumentos));
                    break;
                case "help":
                    ayuda();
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
            String resto = argumentos.substring("task ".length()).trim();
            int separador = resto.indexOf(' ');

            if (separador < 1) {
                out.println("Usage: add task <project> <description>");
                return;
            }

            String proyecto = resto.substring(0, separador);
            String descripcion = resto.substring(separador + 1).trim();

            if (descripcion.startsWith("--id ")) {
                String restoId = descripcion.substring("--id ".length()).trim();
                int separadorId = restoId.indexOf(' ');

                if (separadorId < 1) {
                    out.println("Usage: add task <project> --id <ID> <description>");
                    return;
                }

                String identificador = restoId.substring(0, separadorId);
                String texto = restoId.substring(separadorId + 1).trim();

                gestor.agregarTarea(
                        new NombreProyecto(proyecto),
                        new IdentificadorTarea(identificador),
                        new DescripcionTarea(texto)
                );
                return;
            }

            gestor.agregarTarea(
                    new NombreProyecto(proyecto),
                    new DescripcionTarea(descripcion)
            );
            return;
        }
        out.println("Unknown add command.");
    }

    private void mostrar() {
        for (Proyecto proyecto : gestor.proyectos()) {
            out.println(proyecto.nombre());
            for (Tarea tarea : proyecto.tareas()) {
                String marca = tarea.estado() == EstadoTarea.HECHA ? "x" : " ";

                out.printf("    [%s] %s: %s%n", marca, tarea.identificador(), tarea.descripcion());
            }
            out.println();
        }
    }

    private void ayuda() {
        out.println("Commands:");
        out.println("  show");
        out.println("  add project <project name>");
        out.println("  add task <project> <description>");
        out.println("  add task <project> --id <ID> <description>");
        out.println("  check <task ID>");
        out.println("  uncheck <task ID>");
        out.println("  delete <ID>");
        out.println("  help");
        out.println("  quit");
        out.println("  deadline <ID> <YYYY-MM-DD|none>");
        out.println();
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
        for (Tarea tarea : gestor.tareasPendientesDe(hoy)) {
            out.printf("    [ ] %s: %s%n", tarea.identificador(), tarea.descripcion());
        }
    }
}