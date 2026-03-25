package com.example.turnoslectura.service;

import com.example.turnoslectura.model.TurnoLectura;
import com.example.turnoslectura.repository.TurnoLecturaRepository;
import javafx.scene.control.Alert;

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

    public static String agregar(String nombreAlumno, String libro, String turno) {

        if(nombreAlumno.isEmpty()){
            return mostrarMensaje("error ", "escriba algo", Alert.AlertType.INFORMATION);
        }
        if(libro.isEmpty()){
            return mostrarMensaje("error", "escriba algo", Alert.AlertType.INFORMATION);
        }
        if(turno==null){
            return mostrarMensaje("error", "escriba algo", Alert.AlertType.INFORMATION);
        } else {
          TurnoLectura registros=new TurnoLectura(nombreAlumno, libro, turno);
          repository.guardar(registros);
          return null;
        }
        // TODO:
        /// 1. Validar que nombreAlumno no venga vacío.
        /// 2. Validar que libro no venga vacío.
        /// 3. Validar que turno no sea null.
        // 4. Validar que no exista otro registro con el mismo nombre del alumno.
        /// 5. Crear el objeto TurnoLectura.
        /// 6. Guardarlo en repository.
        /// 7. Regresar null si todo salió bien, o un mensaje de error si algo falla.

    }

    public static String actualizar(String nombreOriginal, String nombreNuevo, String libroNuevo, String turnoNuevo) {
      if(nombreOriginal.isEmpty()){
          return mostrarMensaje("error", "escriba algo", Alert.AlertType.INFORMATION);
        }
        repository.buscarPorNombreAlumno(nombreOriginal);
      if (nombreNuevo==nombreOriginal){

          return mostrarMensaje("error", "escriba algo", Alert.AlertType.INFORMATION);

      }else if(libroNuevo.isEmpty()){

          return mostrarMensaje("error", "escriba algo", Alert.AlertType.INFORMATION);

      }else if(turnoNuevo==null){

          return mostrarMensaje("error", "escriba algo", Alert.AlertType.INFORMATION);
      }else{
          TurnoLectura actualizacion=new TurnoLectura(nombreNuevo, libroNuevo, turnoNuevo);

          repository.actualizarPorNombreAlumno(nombreOriginal, actualizacion);
      }

        // TODO:
        /// 1. Validar que nombreOriginal no sea null o vacío.
        /// 2. Buscar el registro original con repository.buscarPorNombreAlumno(nombreOriginal).
        /// 3. Si no existe, regresar mensaje de error.
        // 4. Validar los nuevos datos.
        // 5. Si el nombre cambió, validar que el nuevo nombre no esté repetido.
        // 6. Modificar el objeto encontrado usando setters.
        // 7. Regresar null si todo salió bien.
       // return "Pendiente implementar método actualizar en service";
        return null;
    }

    public static String eliminar(String nombreAlumno) {
        if(nombreAlumno==null || nombreAlumno.trim().isEmpty()){
            return mostrarMensaje("error", "escriba algo", Alert.AlertType.INFORMATION);
        }else{
            repository.eliminarPorNombreAlumno(nombreAlumno.trim());
        }
         return null;
        // TODO:
        /// 1. Validar que nombreAlumno no venga vacío.
        /// 2. Intentar eliminar con repository.eliminarPorNombreAlumno(nombreAlumno.trim()).
        /// 3. Si no se pudo eliminar, regresar mensaje de error.
        /// 4. Si sí se eliminó, regresar null.
    }
    private static String mostrarMensaje(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
        return titulo;
    }
}
