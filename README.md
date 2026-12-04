
# Task List

## Descripción

Este proyecto es una aplicación de consola desarrollada en Java para organizar tareas por proyectos.

Permite crear proyectos, añadir tareas, cambiar su estado, asignar fechas límite, consultar las tareas pendientes del día, eliminar tareas y mostrar diferentes vistas.

## Requisitos

- Java 8 o superior.
- Maven.
- IntelliJ IDEA (opcional).

## Ejecución

Para ejecutar las pruebas:

```bash
mvn clean test
```

Para compilar el proyecto:

```bash
mvn package
```

Para ejecutar la aplicación con el script incluido:

```bash
chmod +x run
./run
```

También se puede ejecutar la clase `com.codurance.training.tasks.TaskList` desde IntelliJ IDEA.

## Comandos disponibles

### Crear un proyecto

```text
add project Trabajo
```

### Añadir una tarea

```text
add task Trabajo Preparar informe
```

También se puede indicar un identificador personalizado:

```text
add task Trabajo --id TAREA25 Preparar informe
```

Los identificadores personalizados pueden contener letras y números, pero no espacios ni símbolos.

### Cambiar el estado de una tarea

```text
check TAREA25
uncheck TAREA25
```

`check` marca la tarea como hecha y `uncheck` vuelve a dejarla pendiente.

### Asignar una fecha límite

```text
deadline TAREA25 2026-12-20
```

Para quitar la fecha límite:

```text
deadline TAREA25 none
```

El formato de fecha es `AAAA-MM-DD`.

### Consultar las tareas pendientes de hoy

```text
today
```

Muestra las tareas pendientes cuya fecha límite coincide con el día actual.

### Eliminar una tarea

```text
delete TAREA25
```

### Consultar las tareas

```text
view by date
view by deadline
view by project
```

- `view by date`: ordena las tareas por su fecha de creación.
- `view by deadline`: ordena las tareas por fecha límite. Las tareas sin plazo aparecen al final.
- `view by project`: agrupa las tareas por proyecto.

### Ayuda y salida

```text
help
quit
```

## Organización del código

El código se divide en tres paquetes principales:

- `domain`: contiene los objetos del dominio y sus reglas, como `Tarea`, `Proyecto`, `Fecha` e `IdentificadorTarea`.
- `application`: contiene las operaciones de gestión y la interfaz del repositorio.
- `infrastructure`: contiene las implementaciones técnicas, como el repositorio en memoria y el generador de identificadores.

La clase `TaskList` se encarga de interpretar los comandos de consola y mostrar los resultados.

## Pruebas

El proyecto utiliza JUnit 4 y Hamcrest.

Hay pruebas de sistema para comprobar los comandos de la aplicación y pruebas unitarias para comprobar el comportamiento de los objetos del dominio.

Para ejecutar todas las pruebas:

```bash
mvn clean test
```

## Almacenamiento

En esta versión los proyectos y las tareas se almacenan en memoria. Por tanto, los datos se pierden al cerrar la aplicación.