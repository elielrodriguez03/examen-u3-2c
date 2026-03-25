package com.example.turnoslectura.service;

import com.example.turnoslectura.model.TurnoLectura;
import com.example.turnoslectura.repository.TurnoLecturaRepository;

import java.util.List;

public class TurnoLecturaService {
    private final TurnoLecturaRepository repository = new TurnoLecturaRepository();

    // Arreglo obligatorio para cargar el ComboBox.
    private final String[] turnos = {"Mañana", "Tarde"};

    public String[] obtenerTurnos() {
        return turnos;
    }

    public List<TurnoLectura> obtenerTodos() {
        return repository.obtenerTodos();
    }

    // Método ejemplo resuelto.
    public TurnoLectura buscarPorNombreAlumno(String nombreAlumno) {
        if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) {
            return null;
        }
        return repository.buscarPorNombreAlumno(nombreAlumno.trim());
    }

    public String agregar(String nombreAlumno, String libro, String turno) {

        if (nombreAlumno == null || nombreAlumno.trim().isEmpty() ||
                libro == null || libro.trim().isEmpty() ||
                turno == null || turno.trim().isEmpty()) {
            return ("Todos los campos (Nombre, Libro y Turno) son obligatorios.");
        }

        if (repository.buscarPorNombreAlumno(nombreAlumno) != null) {
            return "Ya existe un registro con el nombre de este alumno.";
        }

        repository.agregar(new TurnoLectura(nombreAlumno, libro, turno));


        // TODO:
        // 1. Validar que nombreAlumno no venga vacío.
        // 2. Validar que libro no venga vacío.
        // 3. Validar que turno no sea null.
        // 4. Validar que no exista otro registro con el mismo nombre del alumno.
        // 5. Crear el objeto TurnoLectura.
        // 6. Guardarlo en repository.
        // 7. Regresar null si todo salió bien, o un mensaje de error si algo falla.

        return nombreAlumno;
    }

    public String actualizar(String nombreOriginal, String nombreNuevo, String libroNuevo, String turnoNuevo) {

        if (nombreNuevo == null || nombreNuevo.trim().isEmpty() ||
                libroNuevo == null || libroNuevo.trim().isEmpty() ||
                turnoNuevo == null || turnoNuevo.trim().isEmpty()) {
            return "nombre vacio o libro vacio o  turno vacio";
        }

        if (!nombreOriginal.equalsIgnoreCase(nombreNuevo) && repository.buscarPorNombreAlumno(nombreNuevo) != null) {
            return   ("El nuevo nombre del alumno ya está ocupado por otro registro.");
        }

        TurnoLectura turno = repository.buscarPorNombreAlumno(nombreOriginal);
        if (turno != null) {
            turno.setNombreAlumno(nombreNuevo);
            turno.setLibro(libroNuevo);
            turno.setTurno(turnoNuevo);
        } else {
            return   ("El registro original no fue encontrado.");
        }


        // TODO:
        // 1. Validar que nombreOriginal no sea null o vacío.
        // 2. Buscar el registro original con repository.buscarPorNombreAlumno(nombreOriginal).
        // 3. Si no existe, regresar mensaje de error.
        // 4. Validar los nuevos datos.
        // 5. Si el nombre cambió, validar que el nuevo nombre no esté repetido.
        // 6. Modificar el objeto encontrado usando setters.
        // 7. Regresar null si todo salió bien.

        return nombreOriginal;
    }

    public String eliminar(String nombreAlumno) {

        if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) {
             return  ("Debes especificar un nombre para eliminar.");
        }

        TurnoLectura turno = repository.buscarPorNombreAlumno(nombreAlumno);
        if (turno != null) {
            repository.eliminarPorNombreAlumno(String.valueOf(turno));
        } else {
            return ("No se encontró ningún registro con ese nombre para eliminar.");
        }

        // TODO:
        // 1. Validar que nombreAlumno no venga vacío.
        // 2. Intentar eliminar con repository.eliminarPorNombreAlumno(nombreAlumno.trim()).
        // 3. Si no se pudo eliminar, regresar mensaje de error.
        // 4. Si sí se eliminó, regresar null.

        return nombreAlumno;
    }
}
