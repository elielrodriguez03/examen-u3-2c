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
            return "Todos los campos (Nombre, Libro y Turno) son obligatorios.";
        }

        if (repository.buscarPorNombreAlumno(nombreAlumno.trim()) != null) {
            return "Ya existe un registro con el nombre de este alumno.";
        }

        repository.agregar(new TurnoLectura(nombreAlumno.trim(), libro.trim(), turno));

        return null;
    }

    public String actualizar(String nombreOriginal, String nombreNuevo, String libroNuevo, String turnoNuevo) {
        if (nombreNuevo == null || nombreNuevo.trim().isEmpty() ||
                libroNuevo == null || libroNuevo.trim().isEmpty() ||
                turnoNuevo == null || turnoNuevo.trim().isEmpty()) {
            return "Todos los campos (Nombre, Libro y Turno) son obligatorios.";
        }

        if (!nombreOriginal.equalsIgnoreCase(nombreNuevo.trim()) && repository.buscarPorNombreAlumno(nombreNuevo.trim()) != null) {
            return "El nuevo nombre del alumno ya está ocupado por otro registro.";
        }

        TurnoLectura turno = repository.buscarPorNombreAlumno(nombreOriginal);
        if (turno != null) {
            turno.setNombreAlumno(nombreNuevo.trim());
            turno.setLibro(libroNuevo.trim());
            turno.setTurno(turnoNuevo);
            return null;
        } else {
            return "El registro original no fue encontrado.";
        }
    }

    public String eliminar(String nombreAlumno) {
        if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) {
            return "Debes especificar un nombre para eliminar.";
        }

        boolean eliminado = repository.eliminarPorNombreAlumno(nombreAlumno.trim());

        if (eliminado) {
            return null; // Éxito
        } else {
            return "No se encontró ningún registro con ese nombre para eliminar.";
        }
    }
}