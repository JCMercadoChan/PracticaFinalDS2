package empleados.controller;

import empleados.model.Empleado;
import empleados.repository.EmpleadoRepository;

import java.util.List;

public class EmpleadoController {
    private EmpleadoRepository manejador = new EmpleadoRepository();

    public List<Empleado> obtenerEmpleados() {
        // TODO
        return null;
    }

    public String guardarEmpleado(int id, String nombre, String puesto, String salarioStr) {

        // TODO:
        // validar nombre
        // validar puesto
        // convertir salario
        // buscar empleado
        // insertar o actualizar

        return "";
    }

    public String eliminarEmpleado(int id) {

        // TODO:
        // verificar si existe
        // eliminar

        return "";
    }

    public int getSiguienteId() {
        // TODO
        return 0;
    }
}
