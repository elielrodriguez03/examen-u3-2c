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
        try {
            if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) {
                return "Error: Falta el nombre del alumno";
            }
            if (libro == null || libro.trim().isEmpty()) {
                return "Error: Falta escribir el nombre del libro";
            }
            if (turno == null || turno.trim().isEmpty()) {
                return "Error: debes seleccionar un turno";
            }
            TurnoLectura existente = repository.buscarPorNombreAlumno(nombreAlumno.trim());
            if (existente != null) {
                return "Error ya esta registrado este alumno: " + nombreAlumno.trim();
            }
            TurnoLectura nuevoTurno = new TurnoLectura(nombreAlumno.trim(), libro.trim(), turno.trim());
            repository.guardar(nuevoTurno);
            return null;
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public String actualizar(String nombreOriginal, String nombreNuevo, String libroNuevo, String turnoNuevo) {
        try {
            if (nombreOriginal == null || nombreOriginal.trim().isEmpty()) {
                return "Error: debe escribir un nombre";
            }
            TurnoLectura registro = repository.buscarPorNombreAlumno(nombreOriginal.trim());
            if (registro == null) {
                return "Error: no se encontró ningún registro";
            }
            if (nombreNuevo == null || nombreNuevo.trim().isEmpty()) {
                return "Error: debe escribir el nuevo nombre";
            }
            if (libroNuevo == null || libroNuevo.trim().isEmpty()) {
                return "Error: debe escribir el nuevo libro";
            }
            if (turnoNuevo == null || turnoNuevo.trim().isEmpty()) {
                return "Error: debe escribir el nuevo turno";
            }
            if (!nombreOriginal.trim().equalsIgnoreCase(nombreNuevo.trim())) {
                TurnoLectura posibleDuplicado = repository.buscarPorNombreAlumno(nombreNuevo.trim());
                if (posibleDuplicado != null) {
                    return "Error: ya esta registrado ese nombre" + nombreNuevo;
                }
            }
            registro.setNombreAlumno(nombreNuevo.trim());
            registro.setLibro(libroNuevo.trim());
            registro.setTurno(turnoNuevo.trim());
            return null;
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public String eliminar(String nombreAlumno) {
        try {
            if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) {
                return "Error: escriba el nombre que desea eliminar";
            }
            boolean eliminado = repository.eliminarPorNombreAlumno(nombreAlumno.trim());
            if (!eliminado) {
                return "Error: no se encontró ningún alumno con ese nombre";
            }
            return null;
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}