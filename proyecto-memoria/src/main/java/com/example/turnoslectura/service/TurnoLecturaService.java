package com.example.turnoslectura.service;

import com.example.turnoslectura.model.TurnoLectura;
import com.example.turnoslectura.repository.TurnoLecturaRepository;
import javafx.scene.control.Alert;

import java.util.ArrayList;
import java.util.List;

public class TurnoLecturaService {
    private static final TurnoLecturaRepository repository = new TurnoLecturaRepository();

    private final String[] turnos = {"Mañana", "Tarde"};

    public String[] obtenerTurnos() {
        return turnos;
    }

    public List<TurnoLectura> obtenerTodos() {
        return repository.obtenerTodos();
    }

    // Método ejemplo resuelto.
    public static TurnoLectura buscarPorNombreAlumno(String nombreAlumno) {
        if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) {
            return null;
        }
        return repository.buscarPorNombreAlumno(nombreAlumno.trim());
    }

    public static String agregar(String nombreAlumno, String libro, String turno) {
            if (nombreAlumno.isEmpty()){
                return mostrarMensaje("Error","favor de introducir un nombre", Alert.AlertType.INFORMATION);
            }else if (libro.isEmpty()) {
                return mostrarMensaje("Error","favor de introducir nombre del libro", Alert.AlertType.INFORMATION);
            }else if (turno == null) {
                return mostrarMensaje("Error","favor de escoger una opcion", Alert.AlertType.INFORMATION);
            }else {
                TurnoLectura registros= new TurnoLectura(nombreAlumno,libro,turno);

                repository.guardar(registros);
                return null;
            }
    }

    public static String actualizar(String nombreOriginal, String nombreNuevo, String libroNuevo, String turnoNuevo) {
        // TODO:
        if (nombreOriginal.isEmpty()) {
            return mostrarMensaje("Error", "favor de buscar primero el usuario que se desea actualizar", Alert.AlertType.INFORMATION);
        }
        repository.buscarPorNombreAlumno(nombreOriginal);
        boolean exito;
        if (nombreNuevo == nombreOriginal) {
            return mostrarMensaje("Error", "favor de ingresar un nuevo nombre", Alert.AlertType.INFORMATION);
        } else if (libroNuevo.isEmpty()) {
            return mostrarMensaje("Error", "favor de introducir nombre del libro", Alert.AlertType.INFORMATION);
        } else if (turnoNuevo == null) {
            return mostrarMensaje("Error", "favor de escoger una opcion", Alert.AlertType.INFORMATION);
        } else {
            TurnoLectura actualizacion = new TurnoLectura(nombreNuevo, libroNuevo, turnoNuevo);

            exito = repository.actualizarPorNombreAlumno(nombreOriginal, actualizacion);
        }
        if (exito) {
            return null;
        } else {
            return mostrarMensaje("Error", "No se pudo encontrar al alumno original para actualizar", Alert.AlertType.ERROR);
        }
    }

    public static String eliminar(String nombreAlumno) {
        if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) {
            return mostrarMensaje("Error","favor de introducir un nombre del usuario que desea eliminar", Alert.AlertType.INFORMATION);
        }else {
            repository.eliminarPorNombreAlumno(nombreAlumno.trim());
        }
        return null;
    }

    private static String mostrarMensaje(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
        return titulo;
    }
}
