package com.example.turnoslectura.controller;

import com.example.turnoslectura.model.TurnoLectura;
import com.example.turnoslectura.service.TurnoLecturaService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.List;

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

    // Aquí se guarda el nombre original del registro encontrado para poder actualizarlo.
    private String nombreOriginal;

    @FXML
    public void initialize() {
        cargarTurnos();
        actualizarLista();

        // Listener para cargar datos al hacer clic en un elemento de la lista
        lvRegistros.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                cargarSeleccion(newValue);
            }
        });
    }

    private void cargarTurnos() {
        String[] turnos = service.obtenerTurnos();
        for (String turno : turnos) {
            cbTurno.getItems().add(turno);
        }
    }

    @FXML
    public void agregar() {
        // 1. Leer los datos de los controles
        String nombre = txtNombreAlumno.getText();
        String libro = txtLibro.getText();
        String turno = cbTurno.getValue();

        // 2. Enviar datos al service y recibir posible mensaje de error
        String mensajeError = service.agregar(nombre, libro, turno);

        // 3. Validar respuesta del service
        if (mensajeError != null) {
            mostrarMensaje("Error de validación", mensajeError, Alert.AlertType.ERROR);
        } else {
            // 4. Si todo sale bien, refrescar y limpiar
            actualizarLista();
            limpiar();
            mostrarMensaje("Éxito", "Registro agregado correctamente", Alert.AlertType.INFORMATION);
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

        // Se guarda la referencia lógica del registro original para futuros cambios
        nombreOriginal = registro.getNombreAlumno();
    }

    @FXML
    public void actualizar() {
        // 1. Verificar si se ha buscado o seleccionado un registro previamente
        if (nombreOriginal == null) {
            mostrarMensaje("Atención", "Debe buscar o seleccionar un registro para actualizar", Alert.AlertType.WARNING);
            return;
        }

        // 2. Capturar nuevos valores de los controles
        String nuevoNombre = txtNombreAlumno.getText();
        String nuevoLibro = txtLibro.getText();
        String nuevoTurno = cbTurno.getValue();

        // 3. Mandar al service el nombre original y los nuevos datos
        String mensajeError = service.actualizar(nombreOriginal, nuevoNombre, nuevoLibro, nuevoTurno);

        if (mensajeError != null) {
            mostrarMensaje("Error al actualizar", mensajeError, Alert.AlertType.ERROR);
        } else {
            // 4. Refrescar y limpiar
            actualizarLista();
            limpiar();
            mostrarMensaje("Éxito", "Registro actualizado correctamente", Alert.AlertType.INFORMATION);
        }
    }

    @FXML
    public void eliminar() {
        // 1. Tomar el nombre del alumno actual
        String nombre = txtNombreAlumno.getText();

        // 2. Intentar eliminar a través del service
        String mensajeError = service.eliminar(nombre);

        if (mensajeError != null) {
            mostrarMensaje("Error al eliminar", mensajeError, Alert.AlertType.ERROR);
        } else {
            // 3. Refrescar lista y limpiar controles
            actualizarLista();
            limpiar();
            mostrarMensaje("Éxito", "Registro eliminado correctamente", Alert.AlertType.INFORMATION);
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

        for (TurnoLectura actual : registros) {
            lvRegistros.getItems().add(actual.toString());
        }
    }

    private void cargarSeleccion(String textoSeleccionado) {
        List<TurnoLectura> registros = service.obtenerTodos();

        for (TurnoLectura actual : registros) {
            if (actual.toString().equals(textoSeleccionado)) {
                txtNombreAlumno.setText(actual.getNombreAlumno());
                txtLibro.setText(actual.getLibro());
                cbTurno.setValue(actual.getTurno());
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