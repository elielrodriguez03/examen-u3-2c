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

    String [] turno1={"Mañana","Tarde"};
    public TurnoLecturaService service = new TurnoLecturaService();

    // Aquí se debe guardar el nombre original del registro encontrado.
    // Esta variable es importante para la actualización.
    private String nombreOriginal;
    TurnoLectura s1 = new TurnoLectura();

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
    public void agregar(String nombre,String txtLibroo,String cmbTurnoo) {
        // TODO:
        // 1. Leer los datos de txtNombreAlumno, txtLibro y cbTurno.
        String nombreAlumno = txtNombreAlumno.getText();
        String libro = txtLibro.getText();
        String turno = cbTurno.getValue();

        // Validación básica
        if (nombreAlumno.isEmpty() || libro.isEmpty() || turno == null) {
            mostrarMensaje("Error", "Todos los campos son obligatorios", Alert.AlertType.ERROR);
            return;
        }

        // 2. Enviar esos datos al service.
        String resultado = service.agregar(nombreAlumno, libro, turno);

        // 3. Si el service regresa un mensaje de error, mostrarlo
        if (resultado != null) {
            mostrarMensaje("Error", resultado, Alert.AlertType.ERROR);
        } else {
            // 4. Refrescar lista
            actualizarLista();
            // 5. Limpiar
            limpiar();
            mostrarMensaje("Éxito", "Registro agregado correctamente", Alert.AlertType.INFORMATION);
        }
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
        // TODO:
        // UPDATE NO AGREGA UN REGISTRO NUEVO.
        //

        // Importante:
        // Si nombreOriginal es null, significa que no se ha buscado ni seleccionado ningún registro.
        if (nombreOriginal == null) {
            mostrarMensaje("Error", "Primero debes buscar o seleccionar un registro", Alert.AlertType.ERROR);
            return;
        }

        String nombre = txtNombreAlumno.getText();
        String libro = txtLibro.getText();
        String turno = cbTurno.getValue();

        if (nombre.isEmpty() || libro.isEmpty() || turno == null) {
            mostrarMensaje("Error", "Todos los campos son obligatorios", Alert.AlertType.ERROR);
            return;
        }

        String resultado = service.actualizar(nombreOriginal, nombre, libro, turno);

        if (resultado != null) {
            mostrarMensaje("Error", resultado, Alert.AlertType.ERROR);
        } else {
            actualizarLista();
            limpiar();
            mostrarMensaje("Éxito", "Registro actualizado correctamente", Alert.AlertType.INFORMATION);
        }
    }

    @FXML
    public void eliminar() {
        // TODO:
        // DELETE elimina el registro existente, no solo lo limpia de pantalla.
        //
        // Flujo esperado:
        // 1. Tomar el nombre del alumno desde txtNombreAlumno.
        // 2. Mandarlo al service.
        // 3. El service debe buscar ese nombre en la lista.
        // 4. Si existe, eliminar el objeto de la lista.
        // 5. Refrescar el ListView.
        // 6. Limpiar los controles.
        //
        // Sugerencia:
        // También puedes permitir que primero seleccionen un elemento del ListView
        // y luego presionen Eliminar.

        String nombre = txtNombreAlumno.getText();

        if (nombre.isEmpty()) {
            mostrarMensaje("Error", "Selecciona o escribe un nombre", Alert.AlertType.ERROR);
            return;
        }

        String resultado = service.eliminar(nombre);

        if (resultado != null) {
            mostrarMensaje("Error", resultado, Alert.AlertType.ERROR);
        } else {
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