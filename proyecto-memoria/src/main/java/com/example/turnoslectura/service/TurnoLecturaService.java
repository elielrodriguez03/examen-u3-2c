package com.example.turnoslectura.service;

import com.example.turnoslectura.model.TurnoLectura;
import com.example.turnoslectura.repository.TurnoLecturaRepository;
import java.util.List;

public class TurnoLecturaService {
    private final TurnoLecturaRepository repository = new TurnoLecturaRepository();

    public boolean agregar(String nombre, String libro, String turno) {
        if (nombre.isEmpty() || libro.isEmpty() || turno == null) return false;
        if (repository.buscarPorNombreAlumno(nombre) != null) return false;

        repository.guardar(new TurnoLectura(nombre, libro, turno));
        return true;
    }

    public boolean actualizar(String nombreOriginal, String nuevoNombre, String nuevoLibro, String nuevoTurno) {
        if (nombreOriginal == null) return false;

        TurnoLectura existente = repository.buscarPorNombreAlumno(nombreOriginal);
        if (existente == null) return false;

        if (!nombreOriginal.equalsIgnoreCase(nuevoNombre) && repository.buscarPorNombreAlumno(nuevoNombre) != null) {
            return false;
        }
        existente.setNombreAlumno(nuevoNombre);
        existente.setLibro(nuevoLibro);
        existente.setTurno(nuevoTurno);
        return true;
    }

    public boolean eliminar(String nombre) {
        TurnoLectura existente = repository.buscarPorNombreAlumno(nombre);
        if (existente != null) {
            repository.eliminarPorNombreAlumno(String.valueOf(existente));
            return true;
        }
        return false;
    }

    public TurnoLectura buscar(String nombre) {
        return repository.buscarPorNombreAlumno(nombre);
    }

    public List<TurnoLectura> listar() {
        return repository.obtenerTodos();
    }


}