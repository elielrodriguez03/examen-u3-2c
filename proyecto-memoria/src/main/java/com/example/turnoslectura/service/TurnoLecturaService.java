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
        for (TurnoLectura nombre : repository.registros){
            if (nombre.getNombreAlumno().equalsIgnoreCase(nombreAlumno)){
                throw new IllegalArgumentException("El nombre esta repetido");
            }
        }
        // 5. Crear el objeto TurnoLectura.
        // 6. Guardarlo en repository.
        repository.registros.add(new TurnoLectura(nombreAlumno, libro, turno));
        // 7. Regresar null si todo salió bien, o un mensaje de error si algo falla.
        return null;
        //return "Pendiente implementar método agregar en service";
    }

    public String actualizar(String nombreOriginal, String nombreNuevo, String libroNuevo, String turnoNuevo) {
        // TODO:
        // 1. Validar que nombreOriginal no sea null o vacío.
        // 2. Buscar el registro original con repository.buscarPorNombreAlumno(nombreOriginal).
        // 3. Si no existe, regresar mensaje de error.
        // 4. Validar los nuevos datos.
        // 5. Si el nombre cambió, validar que el nuevo nombre no esté repetido.
        // 6. Modificar el objeto encontrado usando setters.
        // 7. Regresar null si todo salió bien.
        /*
        validarNombre(nombreOriginal);

        TurnoLectura nombreExistente = buscarPorNombreAlumno(nombreOriginal);

        if (nombreExistente != null) {

            nombreExistente.setNombreAlumno(nombreNuevo);
            nombreExistente.setTurno(turnoNuevo);
            nombreExistente.setLibro(libroNuevo);
        } else {
            throw new IllegalArgumentException("no encontrado para actualizar");
        }

         */
        return "Pendiente implementar método actualizar en service";
    }

    public void eliminar(String nombreAlumno) {
        // TODO:
        // 1. Validar que nombreAlumno no venga vacío.
        /*
        validarNombre(nombreAlumno);
        // 2. Intentar eliminar con repository.eliminarPorNombreAlumno(nombreAlumno.trim()).
        // 3. Si no se pudo eliminar, regresar mensaje de error.
        // 4. Si sí se eliminó, regresar null.
        TurnoLectura nombreExistente = buscarPorNombreAlumno(nombreAlumno);

        if (nombreExistente != null) {
            repository.registros.remove(nombreExistente);
        }else {
            mainController.mostrarMensaje("Error", "Nombre no encontrado para eliminar", Alert.AlertType.ERROR);
        }

         */
    }

    public void validarNombre(String nombre){
        if (nombre.isBlank()){
            throw new IllegalArgumentException("El nombre esta vacio");
        }
    }
    public void validarLibro(String libro){
        if (libro.isBlank()){
            throw new IllegalArgumentException("El nombre del libro esta vacio");
        }
    }
    public void validarTurno(String turno){
        if (turno == null || turno.isBlank()){
            throw new IllegalArgumentException("El turno no esta seleccionado");
        }
    }
}