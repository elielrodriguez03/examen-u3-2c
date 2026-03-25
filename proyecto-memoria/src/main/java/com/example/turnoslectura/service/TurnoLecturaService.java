package com.example.turnoslectura.service;

import com.example.turnoslectura.model.TurnoLectura;
import com.example.turnoslectura.repository.TurnoLecturaRepository;

import java.util.List;

public class TurnoLecturaService {

    private final TurnoLecturaRepository repository = new TurnoLecturaRepository();

    // Agregar un nuevo turno de lectura
    public boolean agregar(TurnoLectura turno) {
        if (repository.buscarPorNombreAlumno(turno.getNombreAlumno()) != null) {
            return false; // Ya existe un alumno con ese nombre
        }
        repository.guardar(turno);
        return true;
    }

    // Buscar por nombre de alumno
    public TurnoLectura buscarPorNombreAlumno(String nombre) {
        return repository.buscarPorNombreAlumno(nombre);
    }

    // Actualizar un registro existente
    public boolean actualizar(String nombreOriginal, TurnoLectura turnoNuevo) {
        TurnoLectura existente = repository.buscarPorNombreAlumno(nombreOriginal);
        if (existente == null) {
            return false; // No existe el registro original
        }
        // Si cambió el nombre, validar que no esté repetido
        if (!nombreOriginal.equalsIgnoreCase(turnoNuevo.getNombreAlumno()) &&
                repository.buscarPorNombreAlumno(turnoNuevo.getNombreAlumno()) != null) {
            return false; // El nuevo nombre ya existe
        }
        return repository.actualizarPorNombreAlumno(nombreOriginal, turnoNuevo);
    }

    // Eliminar un registro
    public boolean eliminar(String nombre) {
        return repository.eliminarPorNombreAlumno(nombre);
    }

    // Obtener todos los registros
    public List<TurnoLectura> obtenerTodos() {
        return repository.obtenerTodos();
    }

    // Turnos disponibles para el ComboBox
    public String[] obtenerTurnos() {
        return new String[]{"Mañana", "Tarde", "Noche"};
    }
}
