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
        // 1, 2 y 3 Validar que los datos no vengan vacíos o nulos
        if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) {
            return "El nombre del alumno es obligatorio.";
        }
        if (libro == null || libro.trim().isEmpty()) {
            return "El nombre del libro es obligatorio.";
        }
        if (turno == null) {
            return "Debe seleccionar un turno.";
        }

        // 4. Validar que no exista otro registro con el mismo nombre del alumno.
        if (repository.buscarPorNombreAlumno(nombreAlumno.trim()) != null) {
            return "Ya existe un registro para este alumno.";
        }

        // 5. Crear el objeto TurnoLectura.
        TurnoLectura nuevo = new TurnoLectura(nombreAlumno.trim(), libro.trim(), turno);

        // 6. Guardarlo en repository.
        repository.guardar(nuevo);

        // 7. Regresar null si todo salió bien.
        return null;
    }


    public String actualizar(String nombreOriginal, String nombreNuevo, String libroNuevo, String turnoNuevo) {
        // 1. Validar que nombreOriginal no sea null o vacío.
        if (nombreOriginal == null || nombreOriginal.isEmpty()) {
            return "No se ha seleccionado ningún registro para actualizar.";
        }

        // 2. Buscar el registro original con el repository.
        TurnoLectura registroEncontrado = repository.buscarPorNombreAlumno(nombreOriginal);

        // 3. Si no existe, regresar mensaje de error.
        if (registroEncontrado == null) {
            return "El registro original no existe en la lista.";
        }

        // 4. Validar los nuevos datos (que no estén vacíos).
        if (nombreNuevo == null || nombreNuevo.trim().isEmpty() ||
                libroNuevo == null || libroNuevo.trim().isEmpty() || turnoNuevo == null) {
            return "Los nuevos datos no pueden estar vacíos.";
        }

        // 5. Si el nombre cambió, validar que el nuevo nombre no esté repetido por otro alumno.
        if (!nombreOriginal.equalsIgnoreCase(nombreNuevo.trim())) {
            if (repository.buscarPorNombreAlumno(nombreNuevo.trim()) != null) {
                return "El nuevo nombre ya está registrado para otro alumno.";
            }
        }

        // 6. Modificar el objeto encontrado usando setters.
        registroEncontrado.setNombreAlumno(nombreNuevo.trim());
        registroEncontrado.setLibro(libroNuevo.trim());
        registroEncontrado.setTurno(turnoNuevo);

        // 7. Regresar null si todo salió bien.
        return null;
    }


    public String eliminar(String nombreAlumno) {
        // 1. Validar que nombreAlumno no venga vacío.
        if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) {
            return "Escriba o seleccione el nombre del alumno a eliminar.";
        }

        // 2. Intentar eliminar con repository.
        boolean eliminado = repository.eliminarPorNombreAlumno(nombreAlumno.trim());

        // 3. Si no se pudo eliminar (no existía), regresar mensaje de error.
        if (!eliminado) {
            return "No se encontró ningún registro con ese nombre.";
        }

        // 4. Si sí se eliminó, regresar null.
        return null;
    }
}