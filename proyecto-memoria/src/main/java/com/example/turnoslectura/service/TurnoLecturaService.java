package com.example.turnoslectura.service;

import com.example.turnoslectura.model.TurnoLectura;
import com.example.turnoslectura.repository.TurnoLecturaRepository;

import java.util.List;

public class TurnoLecturaService {
    private final TurnoLecturaRepository repository = new TurnoLecturaRepository();

    // Arreglo obligatorio para cargar el ComboBox.
    private final String[] turnos = {"Mañana", "Tarde"};
    TurnoLectura turno1= new TurnoLectura();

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
        if (nombreAlumno.isBlank() ||libro.isBlank() || turno==null ){
            return "No se pudo agregar";
        } else if (nombreAlumno.equalsIgnoreCase(nombreAlumno)) return "No se pudo agregar";
        else {


        }


        // TODO:
        // 1. Validar que nombreAlumno no venga vacío.
        // 2. Validar que libro no venga vacío.
        // 3. Validar que turno no sea null.
        // 4. Validar que no exista otro registro con el mismo nombre del alumno.
        // 5. Crear el objeto TurnoLectura.
        // 6. Guardarlo en repository.
        // 7. Regresar null si todo salió bien, o un mensaje de error si algo falla.
        return "Pendiente implementar método agregar en service";
    }

    public String actualizar(String nombreOriginal, String nombreNuevo, String libroNuevo, String turnoNuevo) {
          if (nombreOriginal!=null || nombreOriginal.isBlank()){
              return "No se pudo actualizar";
          }
         String nombre1= String.valueOf(repository.buscarPorNombreAlumno(nombreOriginal));{
              return "Error no se encontro el objeto";
          }
          if(nombre1==null || nombre1.isBlank()){
              return "Error con los nuevos datos";

        }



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

    public String eliminar(String nombreAlumno) {
        // TODO:
        // 1. Validar que nombreAlumno no venga vacío.
        // 2. Intentar eliminar con repository.eliminarPorNombreAlumno(nombreAlumno.trim()).
        // 3. Si no se pudo eliminar, regresar mensaje de error.
        // 4. Si sí se eliminó, regresar null.
        return "Pendiente implementar método eliminar en service";
    }
}
