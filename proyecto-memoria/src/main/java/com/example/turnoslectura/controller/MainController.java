package com.example.turnoslectura.controller;

import com.example.turnoslectura.model.TurnoLectura;
import com.example.turnoslectura.service.TurnoLecturaService;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class MainController {

    @FXML private TextField txtNombreAlumno;
    @FXML private TextField txtLibro;
    @FXML private ComboBox<String> cbTurno;
    @FXML private ListView<String> lvRegistros;

    private final TurnoLecturaService service = new TurnoLecturaService();
    private String nombreOriginal;

    @FXML
    public void initialize() {
        cbTurno.getItems().addAll(service.obtenerTurnos());
        actualizarLista();
        lvRegistros.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) cargarSeleccion(newVal);
        });
    }

    @FXML
    public void agregar() {
        String nombre = txtNombreAlumno.getText().trim();
        String libro = txtLibro.getText().trim();
        String turno = cbTurno.getValue();

        if (nombre.isEmpty() || libro.isEmpty() || turno == null) {
            mostrarMensaje("Error", "Todos los campos son obligatorios", Alert.AlertType.ERROR);
            return;
        }

        if (service.agregar(new TurnoLectura(nombre, libro, turno))) {
            actualizarLista();
            limpiar();
        } else {
            mostrarMensaje("Aviso", "Ya existe un alumno con ese nombre", Alert.AlertType.WARNING);
        }
    }

    @FXML
    public void buscar() {
        TurnoLectura registro = service.buscarPorNombreAlumno(txtNombreAlumno.getText().trim());
        if (registro == null) {
            mostrarMensaje("Aviso", "Registro no encontrado", Alert.AlertType.WARNING);
            return;
        }
        cargarDatosEnControles(registro);
    }

    @FXML
    public void actualizar() {
        if (nombreOriginal == null) {
            mostrarMensaje("Error", "Primero busca o selecciona un registro", Alert.AlertType.ERROR);
            return;
        }

        String nombre = txtNombreAlumno.getText().trim();
        String libro = txtLibro.getText().trim();
        String turno = cbTurno.getValue();

        if (nombre.isEmpty() || libro.isEmpty() || turno == null) {
            mostrarMensaje("Error", "Todos los campos son obligatorios", Alert.AlertType.ERROR);
            return;
        }

        if (service.actualizar(nombreOriginal, new TurnoLectura(nombre, libro, turno))) {
            actualizarLista();
            limpiar();
        } else {
            mostrarMensaje("Aviso", "No se pudo actualizar. El nombre ya existe o no se encontró el registro.", Alert.AlertType.WARNING);
        }
    }

    @FXML
    public void eliminar() {
        String nombre = txtNombreAlumno.getText().trim();
        if (nombre.isEmpty()) {
            mostrarMensaje("Error", "Escribe o selecciona un alumno para eliminar", Alert.AlertType.ERROR);
            return;
        }

        if (service.eliminar(nombre)) {
            actualizarLista();
            limpiar();
        } else {
            mostrarMensaje("Aviso", "No se encontró el alumno", Alert.AlertType.WARNING);
        }
    }

    @FXML
    public void limpiar() {
        txtNombreAlumno.clear();
        txtLibro.clear();
        cbTurno.setValue(null);
        lvRegistros.getSelectionModel().clearSelection();
        nombreOriginal = null;
    }

    private void actualizarLista() {
        lvRegistros.getItems().clear();
        for (TurnoLectura r : service.obtenerTodos()) {
            lvRegistros.getItems().add(r.toString());
        }
    }

    private void cargarSeleccion(String textoSeleccionado) {
        for (TurnoLectura actual : service.obtenerTodos()) {
            if (actual.toString().equals(textoSeleccionado)) {
                cargarDatosEnControles(actual);
                break;
            }
        }
    }

    private void cargarDatosEnControles(TurnoLectura registro) {
        txtNombreAlumno.setText(registro.getNombreAlumno());
        txtLibro.setText(registro.getLibro());
        cbTurno.setValue(registro.getTurno());
        nombreOriginal = registro.getNombreAlumno();
    }

    private void mostrarMensaje(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}

