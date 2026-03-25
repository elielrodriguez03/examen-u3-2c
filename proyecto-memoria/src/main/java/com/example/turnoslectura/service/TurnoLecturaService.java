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
        if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) return "El nombre es obligatorio.";
        if (libro == null || libro.trim().isEmpty()) return "El libro es obligatorio.";
        if (turno == null) return "Debe seleccionar un turno.";

        // Validar que no esté repetido
        if (repository.buscarPorNombreAlumno(nombreAlumno.trim()) != null) {
            return "Ya existe un registro con ese nombre de alumno.";
        }

        TurnoLectura nuevo = new TurnoLectura(nombreAlumno.trim(), libro.trim(), turno);
        repository.guardar(nuevo);
        return null; // Éxito
    }

    public String actualizar(String nombreOriginal, String nombreNuevo, String libroNuevo, String turnoNuevo) {
        if (nombreOriginal == null) return "Primero debe buscar o seleccionar un alumno.";

        TurnoLectura registro = repository.buscarPorNombreAlumno(nombreOriginal);
        if (registro == null) return "El registro original ya no existe.";

        // Validar nuevos datos
        if (nombreNuevo.trim().isEmpty() || libroNuevo.trim().isEmpty() || turnoNuevo == null) {
            return "Todos los campos son obligatorios para actualizar.";
        }

        // Si el nombre cambió, revisar que el nuevo no esté ocupado por otro
        if (!nombreOriginal.equalsIgnoreCase(nombreNuevo.trim())) {
            if (repository.buscarPorNombreAlumno(nombreNuevo.trim()) != null) {
                return "El nuevo nombre ya pertenece a otro registro.";
            }
        }

        // Aplicar cambios
        registro.setNombreAlumno(nombreNuevo.trim());
        registro.setLibro(libroNuevo.trim());
        registro.setTurno(turnoNuevo);
        return null; // Éxito
    }

    public String eliminar(String nombreAlumno) {
        if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) return "Escriba el nombre del alumno a eliminar.";

        boolean eliminado = repository.eliminarPorNombreAlumno(nombreAlumno.trim());
        if (!eliminado) return "No se encontró el alumno para eliminar.";

        return null; // Éxito
    }
}
