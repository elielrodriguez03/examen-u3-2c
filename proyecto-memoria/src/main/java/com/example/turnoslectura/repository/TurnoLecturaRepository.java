package com.example.turnoslectura.repository;

import com.example.turnoslectura.model.TurnoLectura;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TurnoLecturaRepository {

    // Lista principal en memoria.
    private final List<TurnoLectura> registros = new ArrayList<>();

    public void guardar(TurnoLectura registro) {
        registros.add(registro);
    }

    public List<TurnoLectura> obtenerTodos() {
        return registros;
    }

    public TurnoLectura buscarPorNombreAlumno(String nombreAlumno) {
        for (int i = 0; i < registros.size(); i++) {
            TurnoLectura actual = registros.get(i);
            if (actual.getNombreAlumno().equalsIgnoreCase(nombreAlumno)) {
                return actual;
            }
        }
        return null;
    }

    public boolean eliminarPorNombreAlumno(String nombreAlumno) {
        for (int i = 0; i < registros.size(); i++) {
            TurnoLectura actual = registros.get(i);
            if (actual.getNombreAlumno().equalsIgnoreCase(nombreAlumno)) {
                registros.remove(i);
                return true;
            }
        }
        return false;
    }
    public boolean actualizarPorNombreAlumno(String nombreAlumno, TurnoLectura nuevoRegistro) {
        for (int i = 0; i < registros.size(); i++) {
            TurnoLectura actual = registros.get(i);
            if (actual.getNombreAlumno().equalsIgnoreCase(nombreAlumno)) {
                registros.set(i, nuevoRegistro);
                return true;
            }
        }
        return false;
    }
}
