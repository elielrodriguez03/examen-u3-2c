package com.example.turnoslectura.service;

import com.example.turnoslectura.model.TurnoLectura;
import com.example.turnoslectura.repository.TurnoLecturaRepository;

import java.util.List;

public class TurnoLecturaService {
    private static final TurnoLecturaRepository repository = new TurnoLecturaRepository();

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

    public static void agregar(String nombreAlumno, String libro, String turno) {
        if (nombreAlumno==null || nombreAlumno.isEmpty()){
            return ;
        }
        if (libro==null || libro.isEmpty()){
            return;
        }
        if (turno==null || turno.isEmpty()){
        }else {
            TurnoLectura registros = new TurnoLectura(nombreAlumno,libro,turno);
            repository.guardar(registros);
        }
        // TODO:

        // 7. Regresar null si todo salió bien, o un mensaje de error si algo falla.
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
        return "Pendiente implementar método actualizar en service";
    }

    public static String eliminar(String nombreAlumno) {
        if (nombreAlumno==null || nombreAlumno.trim().isEmpty()){
            return "ERROR, ingresa nombre de usuario para eliminar";
        }else {
            repository.eliminarPorNombreAlumno(nombreAlumno.trim());
        }
        return null;
        // TODO:
        // 1. Validar que nombreAlumno no venga vacío.
        // 2. Intentar eliminar con repository.eliminarPorNombreAlumno(nombreAlumno.trim()).
        // 3. Si no se pudo eliminar, regresar mensaje de error.
        // 4. Si sí se eliminó, regresar null.
    }
}
