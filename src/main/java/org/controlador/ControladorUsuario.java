package org.controlador; // Ajustado a tu estructura física de carpetas

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import org.modelo.usuario;      // Importación corregida
import org.modelo.usuarioDAO;   // Importación corregida
import org.vista.VistaUsuario; // Importación corregida

public class ControladorUsuario implements ActionListener {

    private VistaUsuario vista;
    private usuarioDAO dao;
    private usuario u = new usuario();

    public ControladorUsuario(VistaUsuario v) {
        this.vista = v;
        this.dao = new usuarioDAO();
        // Escuchamos los tres botones de la vista
        this.vista.btnListar.addActionListener(this);
        this.vista.btnAgregar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnListar) {
            listar();
        }
        if (e.getSource() == vista.btnAgregar) {
            agregar();
            listar();
        }
        if (e.getSource() == vista.btnEliminar) {
            eliminar();
            listar();
        }
    }

    public void listar() {
        DefaultTableModel modeloTabla = (DefaultTableModel) vista.tabla.getModel();
        modeloTabla.setRowCount(0);
        List<usuario> lista = dao.listar();
        Object[] fila = new Object[3];
        for (usuario user : lista) {
            fila[0] = user.getId();
            fila[1] = user.getNombre();
            fila[2] = user.getCorreo();
            modeloTabla.addRow(fila);
        }
    }

    public void agregar() {
        String nom = vista.txtNombre.getText();
        String correo = vista.txtCorreo.getText();

        // Validación básica para evitar campos vacíos
        if (nom.isEmpty() || correo.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Por favor, complete todos los campos");
            return;
        }

        u.setNombre(nom);
        u.setCorreo(correo);
        int r = dao.agregar(u);
        if (r == 1) {
            JOptionPane.showMessageDialog(vista, "¡Usuario agregado con éxito!");
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(vista, "Error al agregar en la base de datos");
        }
    }

    public void eliminar() {
        int fila = vista.tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar una fila de la tabla para eliminar");
        } else {
            int id = Integer.parseInt(vista.tabla.getValueAt(fila, 0).toString());
            int confirmar = JOptionPane.showConfirmDialog(vista, "¿Estás seguro de eliminar este usuario?", "Confirmar", JOptionPane.YES_NO_OPTION);

            if (confirmar == JOptionPane.YES_OPTION) {
                dao.eliminar(id);
                JOptionPane.showMessageDialog(vista, "Usuario eliminado correctamente");
            }
        }
    }

    private void limpiarCampos() {
        vista.txtNombre.setText("");
        vista.txtCorreo.setText("");
        vista.txtNombre.requestFocus();
    }
}