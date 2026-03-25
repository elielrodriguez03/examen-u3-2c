package com.example.turnoslectura.service;

import com.example.turnoslectura.model.TurnoLectura;
import com.example.turnoslectura.repository.TurnoLecturaRepository;

import java.util.ArrayList;
import java.util.List;

public class TurnoLecturaService {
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
        if(nombreAlumno.equals(repository.nombre(nombreAlumno))){
            return "Error";
        }
        if(nombreAlumno == null || nombreAlumno.isBlank()){
            return "Error";
        }
        if(libro == null || libro.isBlank()){
            return "Error";
        }
        if (turno == null){
            return "Error";
        }
        TurnoLectura turnoLectura = new TurnoLectura(nombreAlumno, libro, turno);
        repository.guardar(turnoLectura);
        // 1. Validar que nombreAlumno no venga vacío.
        // 2. Validar que libro no venga vacío.
        // 3. Validar que turno no sea null.
        // 4. Validar que no exista otro registro con el mismo nombre del alumno.
        // 5. Crear el objeto TurnoLectura.
        // 6. Guardarlo en repository.
        // 7. Regresar null si todo salió bien, o un mensaje de error si algo falla.
        return null;
    }

    public String actualizar(String nombreOriginal, String nombreNuevo, String libroNuevo, String turnoNuevo) {
        // 1. Validar que nombreOriginal no sea null o vacío.
        if (nombreOriginal == null || nombreOriginal.isEmpty()) {
            return "Error";
        }

        // 2. Buscar el registro original con el repository.
        TurnoLectura registroEncontrado = repository.buscarPorNombreAlumno(nombreOriginal);

        // 3. Si no existe, regresar mensaje de error.
        if (registroEncontrado == null) {
            return "Error";
        }

        // 4. Validar los nuevos datos (que no estén vacíos).
        if (nombreNuevo == null || nombreNuevo.trim().isEmpty() ||
                libroNuevo == null || libroNuevo.trim().isEmpty() || turnoNuevo == null) {
            return "Error";
        }

        // 5. Si el nombre cambió, validar que el nuevo nombre no esté repetido por otro alumno.
        if (!nombreOriginal.equalsIgnoreCase(nombreNuevo.trim())) {
            if (repository.buscarPorNombreAlumno(nombreNuevo.trim()) != null) {
                return "Error";
            }
        }

        // 6. Modificar el objeto encontrado usando setters.
        registroEncontrado.setNombreAlumno(nombreNuevo.trim());
        registroEncontrado.setLibro(libroNuevo.trim());
        registroEncontrado.setTurno(turnoNuevo);

        // 7. Regresar null si todo salió bien.
        return null;
    }

    public String eliminar(String nombreAlumno) {
        // TODO:
        if (nombreAlumno != null || !nombreAlumno.isBlank()){
            return "Error";
        }
        repository.eliminarPorNombreAlumno(nombreAlumno);
        // 1. Validar que nombreAlumno no venga vacío.
        // 2. Intentar eliminar con repository.eliminarPorNombreAlumno(nombreAlumno.trim()).
        // 3. Si no se pudo eliminar, regresar mensaje de error.
        // 4. Si sí se eliminó, regresar null.
        return null;
    }
}
