package com.example.turnoslectura.controller;

import com.example.turnoslectura.model.TurnoLectura;
import com.example.turnoslectura.service.TurnoLecturaService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.List;

public class Maincontroller {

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

        boolean agregado = TurnoLecturaService.agregar(nombre.trim(), libro.trim(), turno);

        if (agregado) {
            actualizarLista();
            limpiar();
        } else {
            mostrarMensaje("Pendiente", "Completa la lógica de Agregar",Alert.AlertType.INFORMATION);
        }
    }

    // TODO:
        // 1. Leer los datos de txtNombreAlumno, txtLibro y cbTurno.
        // 2. Enviar esos datos al service.
        // 3. Si el service regresa un mensaje de error, mostrarlo con mostrarMensaje(...).
        // 4. Si todo sale bien, refrescar el ListView con actualizarLista().
        // 5. Limpiar los controles. mainControllers("Pendiente", "Completa la lógica de Agregar",Alert.AlertType.INFORMATION);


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

        String nuevoNombre = txtNombreAlumno.getText();
        String nuevoLibro = txtLibro.getText();
        String nuevoTurno = cbTurno.getValue();


        boolean actualizado = TurnoLecturaService.actualizar(nombreOriginal, nuevoNombre.trim(), nuevoLibro.trim(), nuevoTurno);

        if (actualizado) {
            actualizarLista();
            limpiar();
            nombreOriginal = null;
        } else {
            mostrarMensaje("Pendiente", "Completa la lógica de Actualizar", Alert.AlertType.INFORMATION);
        }
    }
        // TODO:
        // UPDATE NO AGREGA UN REGISTRO NUEVO.
        //
        // Flujo esperado:
        // 1. Primero el usuario debe buscar por nombre o seleccionar un elemento del ListView.
        // 2. Cuando eso ocurre, nombreOriginal debe guardar el nombre del registro original.
        // 3. Después el usuario modifica los mismos controles: nombre, libro y turno.
        // 4. Al presionar Actualizar, se manda al service:
        //      - nombreOriginal
        //      - el nuevo nombre escrito en txtNombreAlumno
        //      - el nuevo libro escrito en txtLibro
        //      - el nuevo turno del ComboBox
        // 5. El service debe buscar en la lista el registro que coincida con nombreOriginal.
        // 6. Si lo encuentra, debe cambiar sus datos.
        // 7. Luego se debe refrescar el ListView y limpiar los controles.
        //
        // Importante:
        // Si nombreOriginal es null, significa que no se ha buscado ni seleccionado ningún registro.mostrarMensaje("Pendiente", "Completa la lógica de Actualizar", Alert.AlertType.INFORMATION);

    @FXML
    public void eliminar() {
        String nombre = txtNombreAlumno.getText();


        boolean eliminado = TurnoLecturaService.eliminar(nombre.trim());

        if (eliminado) {
            actualizarLista();
            limpiar();
            nombreOriginal = null;
        } else {
            mostrarMensaje("Pendiente", "Completa la lógica de Eliminar", Alert.AlertType.INFORMATION);
        }
    }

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
        // y luego presionen Eliminar. mostrarMensaje("Pendiente", "Completa la lógica de Eliminar", Alert.AlertType.INFORMATION);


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
