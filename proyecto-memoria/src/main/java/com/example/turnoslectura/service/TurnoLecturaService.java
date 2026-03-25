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
        // 1. Validar que nombreAlumno no venga vacío.
        if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) {
            return "El nombre del alumno no puede estar vacío.";
        }

        // 2. Validar que libro no venga vacío.
        if (libro == null || libro.trim().isEmpty()) {
            return "El libro no puede estar vacío.";
        }

        // 3. Validar que turno no sea null.
        if (turno == null || turno.trim().isEmpty()) {
            return "Debes seleccionar un turno.";
        }

        // 4. Validar que no exista otro registro con el mismo nombre del alumno.
        if (buscarPorNombreAlumno(nombreAlumno) != null) {
            return "Ya existe un alumno registrado con ese nombre.";
        }

        // 5. Crear el objeto TurnoLectura.
        TurnoLectura nuevoTurno = new TurnoLectura(nombreAlumno.trim(), libro.trim(), turno);

        // 6. Guardarlo en repository.
        repository.guardar(nuevoTurno);

        // 7. Regresar null si todo salió bien
        return null;
    }

    public String actualizar(String nombreOriginal, String nombreNuevo, String libroNuevo, String turnoNuevo) {
        // 1. Validar que nombreOriginal no sea null o vacío.
        if (nombreOriginal == null || nombreOriginal.trim().isEmpty()) {
            return "Primero debes buscar o seleccionar un registro para actualizar.";
        }

        // 2. Buscar el registro original
        TurnoLectura registroOriginal = buscarPorNombreAlumno(nombreOriginal);

        // 3. Si no existe, regresar mensaje de error.
        if (registroOriginal == null) {
            return "No se encontró el registro original en la lista.";
        }

        // 4. Validar los nuevos datos.
        if (nombreNuevo == null || nombreNuevo.trim().isEmpty()) {
            return "El nuevo nombre del alumno no puede estar vacío.";
        }
        if (libroNuevo == null || libroNuevo.trim().isEmpty()) {
            return "El nuevo libro no puede estar vacío.";
        }
        if (turnoNuevo == null || turnoNuevo.trim().isEmpty()) {
            return "Debes seleccionar un nuevo turno.";
        }

        // 5. Si el nombre cambió, validar que el nuevo nombre no esté repetido.
        if (!nombreOriginal.equalsIgnoreCase(nombreNuevo.trim())) {
            if (buscarPorNombreAlumno(nombreNuevo) != null) {
                return "El nuevo nombre ya está ocupado por otro registro.";
            }
        }

        // 6. Modificar el objeto encontrado usando setters.
        registroOriginal.setNombreAlumno(nombreNuevo.trim());
        registroOriginal.setLibro(libroNuevo.trim());
        registroOriginal.setTurno(turnoNuevo);

        // 7. Regresar null si todo salió bien.
        return null;
    }

    public String eliminar(String nombreAlumno) {
        // 1. Validar que nombreAlumno no venga vacío.
        if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) {
            return "El nombre del alumno no puede estar vacío.";
        }

        // 2 y 3. Intentar eliminar con repository y validar si se pudo
        boolean eliminado = repository.eliminarPorNombreAlumno(nombreAlumno.trim());
        if (!eliminado) {
            return "No se encontró ningún registro con ese nombre para eliminar.";
        }

        // 4. Si sí se eliminó, regresar null.
        return null;
    }
}