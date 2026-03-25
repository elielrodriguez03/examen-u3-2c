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
    private TurnoLectura[] TurnoLectura;
    private TurnoLectura[] Service;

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


        if (nombre.isEmpty() || libro.isEmpty() || turno == null) {
            mostrarMensaje("Validación", "Por favor, completa todos los campos.", Alert.AlertType.WARNING);
            return;
        }

        String resultado = service.agregar(nombre, libro, turno);

        if (resultado != null) {
            mostrarMensaje("Error", resultado, Alert.AlertType.ERROR);
        } else {
            actualizarLista();
            limpiar();
            mostrarMensaje("Éxito", "Registro agregado correctamente", Alert.AlertType.INFORMATION);
        }
    }

    private void mostrarMensaje(String error) {
    }

    private boolean validar(String nombre, String libro, String turno) {

        return false;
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
        String nombre = this.txtNombreAlumno.getText().trim();

        for(TurnoLectura registro : this.Service) {
            if (registro.getNombreAlumno().equalsIgnoreCase(nombre) && this.validar(nombre, this.txtLibro.getText(),(String)this.cbTurno.getValue())) {
                registro.setLibro(this.txtLibro.getText());
                registro.setTurno((String)this.cbTurno.getValue());
                this.lvRegistros.refresh();
                this.mostrarMensaje("terminado");
                return;
            }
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
