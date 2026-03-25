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
            return "El nombre del alumno no puede estar vacío.";
        }
        if (libro == null || libro.trim().isEmpty()) {
            return "El libro no puede estar vacío.";
        }
        if (turno == null || turno.trim().isEmpty()) {
            return "Debe seleccionar un turno.";
        }
        if (repository.buscarPorNombreAlumno(nombreAlumno.trim()) != null) {
            return "Ya existe un registro con el nombre de este alumno.";
        }

        TurnoLectura nuevoRegistro = new TurnoLectura(nombreAlumno.trim(), libro.trim(), turno);
        repository.guardar(nuevoRegistro);

        return null; // Retorna null indicando que todo salió bien
    }

    public String actualizar(String nombreOriginal, String nombreNuevo, String libroNuevo, String turnoNuevo) {
        if (nombreOriginal == null || nombreOriginal.trim().isEmpty()) {
            return "No se ha seleccionado ningún registro para actualizar.";
        }

        TurnoLectura registroExistente = repository.buscarPorNombreAlumno(nombreOriginal.trim());
        if (registroExistente == null) {
            return "El registro original no se encontró en la lista.";
        }

        if (nombreNuevo == null || nombreNuevo.trim().isEmpty()) {
            return "El nuevo nombre del alumno no puede estar vacío.";
        }
        if (libroNuevo == null || libroNuevo.trim().isEmpty()) {
            return "El nuevo libro no puede estar vacío.";
        }
        if (turnoNuevo == null || turnoNuevo.trim().isEmpty()) {
            return "Debe seleccionar un nuevo turno.";
        }

        // Si el usuario cambió el nombre, verificamos que el nuevo nombre no le pertenezca a otro registro
        if (!nombreOriginal.equalsIgnoreCase(nombreNuevo.trim())) {
            if (repository.buscarPorNombreAlumno(nombreNuevo.trim()) != null) {
                return "El nuevo nombre que intentas asignar ya está registrado para otro alumno.";
            }
        }

        // Se actualizan los datos del objeto (asegúrate de que tu modelo TurnoLectura tenga estos setters)
        registroExistente.setNombreAlumno(nombreNuevo.trim());
        registroExistente.setLibro(libroNuevo.trim());
        registroExistente.setTurno(turnoNuevo);

        return null; // Retorna null indicando éxito
    }

    public String eliminar(String nombreAlumno) {
        if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) {
            return "El nombre del alumno no puede estar vacío para eliminar.";
        }

        boolean eliminado = repository.eliminarPorNombreAlumno(nombreAlumno.trim());
        if (!eliminado) {
            return "No se encontró ningún registro con ese nombre para eliminar.";
        }

        return null; // Retorna null indicando éxito
    }
}