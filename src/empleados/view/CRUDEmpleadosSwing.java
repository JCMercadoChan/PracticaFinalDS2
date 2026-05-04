package empleados.view;

import empleados.controller.EmpleadoController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CRUDEmpleadosSwing {

    private JTable tabla;
    private JTextField idText;
    private JTextField nombreText;
    private JTextField puestoText;
    private JTextField salarioText;

    private DefaultTableModel modelo;
    private EmpleadoController controller;

    public CRUDEmpleadosSwing() {

        controller = new EmpleadoController();

        modelo = new DefaultTableModel(
                new String[]{"Id","Nombre","Puesto","Salario"},0);

        tabla = new JTable(modelo);

        // TODO: agregar botones y eventos
    }

    private void guardar() {
        // TODO: llamar al controlador
    }

    private void eliminar() {
        // TODO
    }

    private void recargar() {
        // TODO: llenar tabla
    }

}
