package com.example.turnoslectura.controller;

import com.example.turnoslectura.model.TurnoLectura;
import com.example.turnoslectura.service.TurnoLecturaService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.List;

public class MainController {

    @FXML
    private TextField txtNombreAlumno;

    @FXML
    private TextField txtLibro;

    @FXML
    private ComboBox<String> cbTurno;

    @FXML
    private ListView<String> lvRegistros;

    private final TurnoLecturaService service = new TurnoLecturaService();

    // Aquí se guarda el nombre original del registro encontrado.
    // Esta variable es importante para la actualización.
    private String nombreOriginal;

    @FXML
    public void initialize() {
        cargarTurnos();
        actualizarLista();

        // Si el alumno selecciona un elemento del ListView,
        // también puede cargar sus datos en los mismos controles.
        lvRegistros.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                cargarSeleccion(newValue);
            }
        });
    }

    private void cargarTurnos() {
        String[] turnos = service.obtenerTurnos();
        for (int i = 0; i < turnos.length; i++) {
            cbTurno.getItems().add(turnos[i]);
        }
    }

    @FXML
    public void agregar() {
        // 1. Leer los datos
        String nombre = txtNombreAlumno.getText();
        String libro = txtLibro.getText();
        String turno = cbTurno.getValue();

        // 2. Enviar esos datos al service
        String respuestaError = service.agregar(nombre, libro, turno);

        if (respuestaError != null) {
            // 3. Si hay error, mostrarlo
            mostrarMensaje("Error de validación", respuestaError, Alert.AlertType.ERROR);
        } else {
            // 4. Si todo sale bien, refrescar el ListView
            actualizarLista();
            // 5. Limpiar los controles
            limpiar();
            mostrarMensaje("Éxito", "Registro agregado correctamente.", Alert.AlertType.INFORMATION);
        }
    }

    @FXML
    public void buscar() {
        // Este método ya viene resuelto como ejemplo.
        TurnoLectura registro = service.buscarPorNombreAlumno(txtNombreAlumno.getText());

        if (registro == null) {
            mostrarMensaje("Aviso", "Registro no encontrado", Alert.AlertType.WARNING);
            return;
        }

        txtNombreAlumno.setText(registro.getNombreAlumno());
        txtLibro.setText(registro.getLibro());
        cbTurno.setValue(registro.getTurno());

        // Aquí se guarda la referencia lógica del registro original.
        nombreOriginal = registro.getNombreAlumno();
    }

    @FXML
    public void actualizar() {
        // Validar primero si hay un registro seleccionado o buscado
        if (nombreOriginal == null || nombreOriginal.isEmpty()) {
            mostrarMensaje("Aviso", "Primero debes buscar o seleccionar un registro para actualizar.", Alert.AlertType.WARNING);
            return;
        }

        // Leer los datos que el usuario haya modificado en pantalla
        String nuevoNombre = txtNombreAlumno.getText();
        String nuevoLibro = txtLibro.getText();
        String nuevoTurno = cbTurno.getValue();

        // Enviar al service el nombre original y los nuevos datos
        String respuestaError = service.actualizar(nombreOriginal, nuevoNombre, nuevoLibro, nuevoTurno);

        if (respuestaError != null) {
            mostrarMensaje("Error al actualizar", respuestaError, Alert.AlertType.ERROR);
        } else {
            // Si es null, fue exitoso
            actualizarLista();
            limpiar();
            mostrarMensaje("Éxito", "Registro actualizado correctamente.", Alert.AlertType.INFORMATION);
        }
    }

    @FXML
    public void eliminar() {
        // 1. Tomar el nombre del alumno
        String nombreAEliminar = txtNombreAlumno.getText();

        if (nombreAEliminar == null || nombreAEliminar.isEmpty()) {
            mostrarMensaje("Aviso", "Ingresa o selecciona un registro para eliminar.", Alert.AlertType.WARNING);
            return;
        }

        // 2. Mandarlo al service
        String respuestaError = service.eliminar(nombreAEliminar);

        if (respuestaError != null) {
            // 3. Mostrar mensaje si algo falló o no existe
            mostrarMensaje("Error", respuestaError, Alert.AlertType.ERROR);
        } else {
            // 4 y 5. Refrescar ListView, limpiar y notificar éxito
            actualizarLista();
            limpiar();
            mostrarMensaje("Éxito", "Registro eliminado correctamente.", Alert.AlertType.INFORMATION);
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

    // Método de ejemplo resuelto.
    private void actualizarLista() {
        lvRegistros.getItems().clear();
        List<TurnoLectura> registros = service.obtenerTodos();

        for (int i = 0; i < registros.size(); i++) {
            lvRegistros.getItems().add(registros.get(i).toString());
        }
    }

    // Método de ejemplo resuelto.
    private void cargarSeleccion(String textoSeleccionado) {
        List<TurnoLectura> registros = service.obtenerTodos();

        for (int i = 0; i < registros.size(); i++) {
            TurnoLectura actual = registros.get(i);

            if (actual.toString().equals(textoSeleccionado)) {
                txtNombreAlumno.setText(actual.getNombreAlumno());
                txtLibro.setText(actual.getLibro());
                cbTurno.setValue(actual.getTurno());

                // También aquí se guarda el registro original.
                nombreOriginal = actual.getNombreAlumno();
                break;
            }
        }
    }

    private void mostrarMensaje(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}