package com.example.turnoslectura.service;

import com.example.turnoslectura.model.TurnoLectura;
import com.example.turnoslectura.repository.TurnoLecturaRepository;

import java.io.IOException;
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
        // TODO:
        // 1. Validar que nombreAlumno no venga vacío.
        // 2. Validar que libro no venga vacío.
        // 3. Validar que turno no sea null.
        validate(nombreAlumno, libro, turno);
        // 4. Validar que no exista otro registro con el mismo nombre del alumno.
        for (TurnoLectura turnoLectura : obtenerTodos()){
            if (turnoLectura.getNombreAlumno().equalsIgnoreCase(nombreAlumno)){
                throw new IllegalArgumentException("Este alumno ya existe");
            }

        }
        // 5. Crear el objeto TurnoLectura.
        // 6. Guardarlo en repository.
        repository.guardar(new TurnoLectura(nombreAlumno, libro, turno));

        // 7. Regresar null si todo salió bien, o un mensaje de error si algo falla.
        return null;
    }

    public String actualizar(int index, String nombreOriginal, String nombreNuevo, String libroNuevo, String turnoNuevo) {
        // TODO:
        // 1. Validar que nombreOriginal no sea null o vacío.



        if (nombreOriginal==null || nombreOriginal.isBlank()){
            throw new IllegalArgumentException();
        }
        // 2. Buscar el registro original con repository.buscarPorNombreAlumno(nombreOriginal).
        repository.buscarPorNombreAlumno(nombreOriginal);
        // 3. Si no existe, regresar mensaje de error.


        for (TurnoLectura turnoLectura : obtenerTodos()){
            if (!turnoLectura.getNombreAlumno().equalsIgnoreCase(nombreNuevo)){
                turnoLectura.setNombreAlumno(nombreNuevo);
                turnoLectura.setLibro(libroNuevo);
                turnoLectura.setTurno(turnoNuevo);
            } else {
                throw new IllegalArgumentException("No existe");
            }
        }







        // 4. Validar los nuevos datos.
        validateNuevos(nombreNuevo, libroNuevo, turnoNuevo);
        // 5. Si el nombre cambió, validar que el nuevo nombre no esté repetido.

        // 6. Modificar el objeto encontrado usando setters.
        // 7. Regresar null si todo salió bien.
        return null;
    }

    public String eliminar(int index, String nombreAlumno) {
        // TODO:
        // 1. Validar que nombreAlumno no venga vacío.
        if (nombreAlumno==null || nombreAlumno.isBlank()){
            throw new IllegalArgumentException("El nombre esta vacio, no hay nada que eliminar");
        }
        // 2. Intentar eliminar con repository.eliminarPorNombreAlumno(nombreAlumno.trim()).
        repository.eliminarPorNombreAlumno(nombreAlumno.trim());
        // 3. Si no se pudo eliminar, regresar mensaje de error.
        for (TurnoLectura turnoLectura : obtenerTodos()){
            if (turnoLectura.getNombreAlumno().equalsIgnoreCase(nombreAlumno)){
                throw new IllegalArgumentException("No se puedo eliminar");
            }
        }
        // 4. Si sí se eliminó, regresar null.
        return null;
    }

    public void validate(String nombreAlumno, String libro, String turno){
        if (nombreAlumno == null || nombreAlumno.isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if (libro == null || libro.isEmpty()){
            throw new IllegalArgumentException("El libro no puede estar vacio");
        }
        if (turno == null || turno.isEmpty()){
            throw new IllegalArgumentException("El turno no puede estar vacio");
        }
    }

    public void validateNuevos(String nombreNuevo, String libroNuevo, String turnoNuevo){
        if (nombreNuevo == null || nombreNuevo.isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if (libroNuevo == null || libroNuevo.isEmpty()){
            throw new IllegalArgumentException("El libro no puede estar vacio");
        }
        if (turnoNuevo == null || turnoNuevo.isEmpty()){
            throw new IllegalArgumentException("El turno no puede estar vacio");
        }
    }
//public void updateContact(int index, String nombre, String telefono, String parentesco) {
//
//        validate(nombre, telefono, parentesco);
//
//        Contact contacto = lista.get(index);
//
//        contacto.setNombre(nombre);
//        contacto.setTelefono(telefono);
//        contacto.setParentesco(parentesco);
//    }

}
