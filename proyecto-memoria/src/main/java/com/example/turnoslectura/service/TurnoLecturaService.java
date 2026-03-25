package com.example.turnoslectura.service;

import com.example.turnoslectura.controller.MainController;
import com.example.turnoslectura.model.TurnoLectura;
import com.example.turnoslectura.repository.TurnoLecturaRepository;
import javafx.scene.control.Alert;

import java.util.List;

public class TurnoLecturaService {
    private final MainController mainController = new MainController();
    private final TurnoLecturaRepository repository = new TurnoLecturaRepository();

    // Arreglo obligatorio para cargar el ComboBox.
    private final String[] turnos = {"Mañana", "Tarde"};

    public String[] obtenerTurnos() {
        return turnos;
    }

    public List<TurnoLectura> obtenerTodos() {
        return repository.obtenerTodos();
    }

    // Método ejemplo resuelto.
    public TurnoLectura buscarPorNombreAlumno(String nombreAlumno) {
        if (nombreAlumno == null || nombreAlumno.trim().isEmpty()) {
            return null;
        }
        return repository.buscarPorNombreAlumno(nombreAlumno.trim());
    }

    public String agregar(String nombreAlumno, String libro, String turno) {
        // TODO:
        // 1. Validar que nombreAlumno no venga vacío.
        validarNombre(nombreAlumno);
        // 2. Validar que libro no venga vacío.
        validarLibro(libro);
        // 3. Validar que turno no sea null.
        validarTurno(turno);
        // 4. Validar que no exista otro registro con el mismo nombre del alumno.
        for (TurnoLectura nombre : repository.obtenerTodos()){
            if (nombre.getNombreAlumno().equalsIgnoreCase(nombreAlumno)){
                throw new IllegalArgumentException("El nombre esta repetido");
            }
        }
        // 5. Crear el objeto TurnoLectura.
        // 6. Guardarlo en repository.
        repository.obtenerTodos().add(new TurnoLectura(nombreAlumno, libro, turno));
        // 7. Regresar null si todo salió bien, o un mensaje de error si algo falla.
        return null;
    }

    public String actualizar(String nombreOriginal, String nombreNuevo, String libroNuevo, String turnoNuevo) {
        // TODO:
        // 1. Validar que nombreOriginal no sea null o vacío.
        validarNombre(nombreOriginal);
        // 2. Buscar el registro original con repository.buscarPorNombreAlumno(nombreOriginal).
        TurnoLectura nombreExistente = buscarPorNombreAlumno(nombreOriginal);
        // 3. Si no existe, regresar mensaje de error.
        if (nombreExistente == null) {
            return "Nose encontró el registro para actualizar";
        }
        // 4. Validar los nuevos datos.
        validarNombre(nombreNuevo);
        validarLibro(libroNuevo);
        validarTurno(turnoNuevo);
        // 5. Si el nombre cambió, validar que el nuevo nombre no esté repetido.
        if (!nombreOriginal.equalsIgnoreCase(nombreNuevo)) {
            if (buscarPorNombreAlumno(nombreNuevo) != null) {
                return "El nuevo nombre ya existe en otro registro";
            }
        }
        // 6. Modificar el objeto encontrado usando setters.
        nombreExistente.setNombreAlumno(nombreNuevo);
        nombreExistente.setLibro(libroNuevo);
        nombreExistente.setTurno(turnoNuevo);
        // 7. Regresar null si todo salió bien.
        return null;
    }

    public String eliminar(String nombreAlumno) {
        // TODO:
        // 1. Validar que nombreAlumno no venga vacío.
        validarNombre(nombreAlumno);
        // 2. Intentar eliminar con repository.eliminarPorNombreAlumno(nombreAlumno.trim()).
        TurnoLectura nombreExistente = buscarPorNombreAlumno(nombreAlumno);
        // 3. Si no se pudo eliminar, regresar mensaje de error.
        if (nombreExistente != null) {
            repository.obtenerTodos().remove(nombreExistente);
            // 4. Si sí se eliminó, regresar null.
            return null;
        } else {
            return "nmbre no encontrado para eliminar";
        }
    }

    public void validarNombre(String nombre){
        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre esta vacio");
        }
    }
    public void validarLibro(String libro){
        if (libro == null || libro.isBlank()){
            throw new IllegalArgumentException("El nombre del libro esta vacio");
        }
    }
    public void validarTurno(String turno){
        if (turno == null || turno.isBlank()){
            throw new IllegalArgumentException("El turno no esta seleccionado");
        }
    }
}