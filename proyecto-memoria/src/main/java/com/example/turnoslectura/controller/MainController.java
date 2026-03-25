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

    // Aquí se debe guardar el nombre original del registro encontrado.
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
        String nombre = txtNombreAlumno.getText();
        String libro = txtLibro.getText();
        String turno = cbTurno.getValue();

        String resultado = service.agregar(nombre, libro, turno);

        if (resultado != null) { // Si hay error
            mostrarMensaje("Error al agregar", resultado, Alert.AlertType.ERROR);
        } else { // Si todo salió bien
            actualizarLista();
            limpiar();
            mostrarMensaje("Éxito", "Registro agregado correctamente.", Alert.AlertType.INFORMATION);
        }
    }

    @FXML
    public void buscar() {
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
        if (nombreOriginal == null) {
            mostrarMensaje("Atención", "Primero debes buscar o seleccionar un registro de la lista para actualizar.", Alert.AlertType.WARNING);
            return;
        }

        String nombreNuevo = txtNombreAlumno.getText();
        String libroNuevo = txtLibro.getText();
        String turnoNuevo = cbTurno.getValue();

        String resultado = service.actualizar(nombreOriginal, nombreNuevo, libroNuevo, turnoNuevo);

        if (resultado != null) { // Si hay error
            mostrarMensaje("Error al actualizar", resultado, Alert.AlertType.ERROR);
        } else { // Si todo salió bien
            actualizarLista();
            limpiar();
            mostrarMensaje("Éxito", "Registro actualizado correctamente.", Alert.AlertType.INFORMATION);
        }
    }

    @FXML
    public void eliminar() {
        String nombreAEliminar = txtNombreAlumno.getText();

        String resultado = service.eliminar(nombreAEliminar);

        if (resultado != null) { // Si hay error
            mostrarMensaje("Error al eliminar", resultado, Alert.AlertType.ERROR);
        } else { // Si todo salió bien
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

    private void actualizarLista() {
        lvRegistros.getItems().clear();
        List<TurnoLectura> registros = service.obtenerTodos();

        for (int i = 0; i < registros.size(); i++) {
            lvRegistros.getItems().add(registros.get(i).toString());
        }
    }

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