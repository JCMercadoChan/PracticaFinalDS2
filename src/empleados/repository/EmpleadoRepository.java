package empleados.repository;

import empleados.model.Empleado;

import java.io.*;
import java.util.ArrayList;

public class EmpleadoRepository {
    private ArrayList<Empleado> empleados = new ArrayList<>();
    private int siguienteId = 1;
    private final String ARCHIVO = "empleados.csv";

    public void insertar(String nombre, String puesto, double salario) {
        // TODO: crear empleado y agregarlo a la lista
    }

    public ArrayList<Empleado> getEmpleados() {
        // TODO: devolver lista
        return null;
    }

    public Empleado buscarPorId(int id) {
        // TODO: recorrer lista y buscar empleado
        return null;
    }

    public void actualizar(int id, String nombre, String puesto, double salario) {
        // TODO: actualizar datos del empleado encontrado
    }

    public void eliminar(int id) {
        // TODO: eliminar empleado de la lista
    }

    private void guardarCSV() {
       /*
        // 1. Crear FileWriter
        try (PrintWriter w = new PrintWriter(new FileWriter(ARCHIVO))) {
            // 2. Escribir encabezados
            w.println("id,nombre,puesto,salario");
            // 3. Recorrer lista y escribir datos
            for (Empleado empleado : empleados) {
                w.println(
                        empleado.getId() + "," +
                                empleado.getNombre().replace(",", " ") + "," +
                                empleado.getPuesto().replace(",", " ") + "," +
                                empleado.getSalario()
                );
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        */
    }

    private void cargarCSV() {
        /*
        // 1. Verificar si el archivo existe
        File f = new File(ARCHIVO);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;
            boolean header = true;

            // 2. Leer línea por línea
            while ((linea = br.readLine()) != null) {
                if (header) { header = false; continue; }
                // 3. Separar datos con split(",")
                String[] partes = linea.split(",");
                int id = Integer.parseInt(p[0]);
                // 4. Crear objetos Empleado
                empleados.add(new Empleado(id,p[1],p[2], Double.parseDouble(p[3])));
                // 5. Actualizar siguienteId
                if (id >= siguienteId) siguienteId = id + 1;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

         */
    }
}
