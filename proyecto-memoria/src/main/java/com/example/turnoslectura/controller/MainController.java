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



    // Aquí se debe guardar el nombre original del registro encontrado.k
    // Esta variable es importante para la actualización.
    private String nombreOriginal;

    @FXML
    public void initialize() {
        cargarTurnos();
        actualizarLista();

        // Si el alumno selecciona un elemento del ListView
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
        // TODO:
        // 1. Leer los datos de txtNombreAlumno, txtLibro y cbTurno.
        // 2. Enviar esos datos al service.
        // 3. Si el service regresa un mensaje de error, mostrarlo con mostrarMensaje(...).

        // 4. Si todo sale bien, refrescar el ListView con actualizarLista().
        // 5. Limpiar los controles.
        String nombre = txtNombreAlumno.getText().trim();
        String libro = txtLibro.getText().trim();
        String turno = cbTurno.getValue();
        String resultado= service.agregar(nombre,libro,turno);
        if (resultado != null) {
            mostrarMensaje("Pendiente", "Completa la lógica de Agregar", Alert.AlertType.INFORMATION);
            return;

        }
        actualizarLista();
        limpiar();


    }

    @FXML
    public void buscar() {
        // Este método ya viene resuelto como ejemplo.
        // Sirve para que entiendan el flujo de búsqueda antes de hacer update y delete.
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
            mostrarMensaje("Aviso", "Primero debes buscar o seleccionar un registro", Alert.AlertType.WARNING);
            return;
        }

        String nombreNuevo = txtNombreAlumno.getText();
        String libroNuevo = txtLibro.getText();
        String turnoNuevo = cbTurno.getValue();

        String resultado = service.actualizar(
                nombreOriginal,
                nombreNuevo,
                libroNuevo,
                turnoNuevo
        );

        if (resultado != null) {
            mostrarMensaje("Error", resultado, Alert.AlertType.ERROR);
            return;
        }

        actualizarLista();
        limpiar();
    }

    @FXML
    public void eliminar() {
        String nombre = txtNombreAlumno.getText();

        String resultado = service.eliminar(nombre);

        if (resultado != null) {
            mostrarMensaje("Error", resultado, Alert.AlertType.ERROR);
            return;
        }

        actualizarLista();
        limpiar();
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
    // Recarga el contenido visual del ListView con lo que haya actualmente en la lista.
    private void actualizarLista() {
        lvRegistros.getItems().clear();
        List<TurnoLectura> registros = service.obtenerTodos();

        for (int i = 0; i < registros.size(); i++) {
            lvRegistros.getItems().add(registros.get(i).toString());
        }
    }

    // Método de ejemplo resuelto.
    // Carga en los controles el registro seleccionado desde el ListView.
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
