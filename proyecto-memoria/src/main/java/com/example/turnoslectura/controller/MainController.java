package com.example.turnoslectura.controller;

import com.example.turnoslectura.model.TurnoLectura;
import com.example.turnoslectura.service.TurnoLecturaService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.paint.Color;

public class MainController {

    @FXML private TextField txtNombreAlumno, txtLibro;

    @FXML private ComboBox<String> cbTurno;

    @FXML private ListView<TurnoLectura> lvTurnos;

    @FXML private Label lblStatus;

    private final TurnoLecturaService service = new TurnoLecturaService();
    private String nombreOriginal = null;


    @FXML
    public void initialize() {
        cbTurno.setItems(FXCollections.observableArrayList("Mañana", "Tarde"));
        lvTurnos.getSelectionModel().selectedItemProperty();
    }

    @FXML
    private void agregar() {
        boolean exito = service.agregar(txtNombreAlumno.getText(), txtLibro.getText(), cbTurno.getValue());
        if (exito) {
            mensaje("Agregado correctamente", Color.GREEN);
            actualizarLista();
            limpiar();
        } else {
            mensaje("Error: Datos inválidos o nombre repetido", Color.RED);
        }
    }

    @FXML
    private void buscar() {
        TurnoLectura t = service.buscar(txtNombreAlumno.getText());
        if (t != null) {
            cargarDatos(t);
            mensaje("Registro localizado", Color.BLUE);
        } else {
            mensaje("No se encontró al alumno", Color.RED);
        }
    }

    @FXML
    private void actualizar() {
        boolean exito = service.actualizar(nombreOriginal, txtNombreAlumno.getText(), txtLibro.getText(), cbTurno.getValue());
        if (exito) {
            mensaje("Actulizado correcramente" ,Color.GREEN);
            actualizarLista();
            limpiar();
        } else {
            mensaje("Error: No se pudo actualizar", Color.RED);
        }
    }

    @FXML
    private void eliminar() {
        boolean exito = service.eliminar(txtNombreAlumno.getText());
        if (exito) {
            mensaje("Registro eliminado", Color.ORANGE);
            actualizarLista();
            limpiar();
        } else {
            mensaje("No existe el registro a eliminar", Color.RED);
        }
    }

    @FXML
    private void limpiar() {
        txtNombreAlumno.clear();
        txtLibro.clear();
        cbTurno.setValue(null);
        nombreOriginal = null;
    }

    private void cargarDatos(TurnoLectura t) {
        txtNombreAlumno.setText(t.getNombreAlumno());
        txtLibro.setText(t.getLibro());
        cbTurno.setValue(t.getTurno());
        nombreOriginal = t.getNombreAlumno();
    }
    public MainController(ListView<TurnoLectura> lvTurnos, Label lblStatus) {
        this.lvTurnos = lvTurnos;
        this.lblStatus = lblStatus;
    }

    private void actualizarLista() {
        lvTurnos.setItems(FXCollections.observableArrayList(service.listar()));
    }

    private void mensaje(String t, Color c) {
        lblStatus.setText(t);
        lblStatus.setTextFill(c);
    }
}

