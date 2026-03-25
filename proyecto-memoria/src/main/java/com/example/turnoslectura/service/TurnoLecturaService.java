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
        if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) {
            return "Agregue el nombre del alumno";
        }
        if (libro == null || libro.trim().isEmpty()) {
            return "Agregue el nombre del libro";
        }
        if (turno == null || turno.trim().isEmpty()) {
            return "Seleccione un turno";
        }
        if (repository.buscarPorNombreAlumno(nombreAlumno.trim()) != null) {
            return "Ya existe un alumno registrado con este nombre";
        }

        TurnoLectura nuevoRegistro = new TurnoLectura(nombreAlumno.trim(), libro.trim(), turno);
        repository.guardar(nuevoRegistro);

        return null; // Retorna null indicando que todo salió bien
    }

    public String actualizar(String nombreOriginal, String nombreNuevo, String libroNuevo, String turnoNuevo) {
        if (nombreOriginal == null || nombreOriginal.trim().isEmpty()) {
            return "Seleccione un registro para actualizar";
        }

        TurnoLectura registroExistente = repository.buscarPorNombreAlumno(nombreOriginal.trim());
        if (registroExistente == null) {
            return "El registro no se encuentra";
        }

        if (nombreNuevo == null || nombreNuevo.trim().isEmpty()) {
            return "Agregue el nombre del alumno";
        }
        if (libroNuevo == null || libroNuevo.trim().isEmpty()) {
            return "Agregue un nombre al libro";
        }
        if (turnoNuevo == null || turnoNuevo.trim().isEmpty()) {
            return "Seleccione un turno";
        }

        if (!nombreOriginal.equalsIgnoreCase(nombreNuevo.trim())) {
            if (repository.buscarPorNombreAlumno(nombreNuevo.trim()) != null) {
                return "Ya hay un alumno con este nombre";
            }
        }
        return null;
    }

    public String eliminar(String nombreAlumno) {
        if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) {
            return "El nombre del alumno esta vacio";
        }

        boolean eliminado = repository.eliminarPorNombreAlumno(nombreAlumno.trim());
        if (!eliminado) {
            return "No hay un registro con este nombre";
        }
        return null;
    }
}
