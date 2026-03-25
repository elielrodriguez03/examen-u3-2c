package com.example.turnoslectura.repository;

import com.example.turnoslectura.model.TurnoLectura;
import java.util.ArrayList;
import java.util.List;

public class TurnoLecturaRepository {

    private final List<TurnoLectura> registros = new ArrayList<>();

    public void guardar(TurnoLectura registro) {
        registros.add(registro);
    }

    public List<TurnoLectura> obtenerTodos() {
        return registros;
    }

    public TurnoLectura buscarPorNombreAlumno(String nombreAlumno) {
        for (TurnoLectura actual : registros) {
            if (actual.getNombreAlumno().equalsIgnoreCase(nombreAlumno)) {
                return actual;
            }
        }
        return null;
    }

    public boolean eliminarPorNombreAlumno(String nombreAlumno) {
        return registros.removeIf(r -> r.getNombreAlumno().equalsIgnoreCase(nombreAlumno));
    }

    public boolean actualizarPorNombreAlumno(String nombreOriginal, TurnoLectura nuevoRegistro) {
        for (int i = 0; i < registros.size(); i++) {
            if (registros.get(i).getNombreAlumno().equalsIgnoreCase(nombreOriginal)) {
                registros.set(i, nuevoRegistro);
                return true;
            }
        }
        return false;
    }
}

