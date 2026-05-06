package org.vista; // Ajustado a tu estructura física de carpetas

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class VistaUsuario extends JFrame {

    public JTable tabla;
    public DefaultTableModel modelo;
    public JTextField txtNombre, txtCorreo;
    public JButton btnListar, btnAgregar, btnEliminar;

    // --- PALETA DE COLORES (DARK MODE) ---
    Color fondoOscuro = new Color(43, 43, 43);
    Color fondoComponente = new Color(60, 63, 65);
    Color textoBlanco = new Color(187, 187, 187);
    Color azulBotones = new Color(30, 115, 190);
    Color verdeAgregar = new Color(76, 120, 78);
    Color rojoEliminar = new Color(153, 51, 51);

    public VistaUsuario() {
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle("Mantenimiento de Usuarios - MVC");
        setSize(600, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(fondoOscuro); // Fondo principal oscuro
    }

    private void inicializarComponentes() {
        // --- FORMULARIO (NORTE) ---
        JPanel pnlFormulario = new JPanel(new GridLayout(2, 2, 10, 10));
        pnlFormulario.setBackground(fondoOscuro);
        pnlFormulario.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(textoBlanco), "Datos del Usuario", 0, 0, null, textoBlanco));

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setForeground(textoBlanco);
        txtNombre = new JTextField();
        estilizarCampo(txtNombre);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setForeground(textoBlanco);
        txtCorreo = new JTextField();
        estilizarCampo(txtCorreo);

        pnlFormulario.add(lblNombre);
        pnlFormulario.add(txtNombre);
        pnlFormulario.add(lblCorreo);
        pnlFormulario.add(txtCorreo);

        // --- TABLA (CENTRO) ---
        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("NOMBRE");
        modelo.addColumn("CORREO");

        tabla = new JTable(modelo);
        tabla.setBackground(fondoComponente);
        tabla.setForeground(Color.WHITE);
        tabla.setGridColor(fondoOscuro);
        tabla.setRowHeight(25);
        tabla.setSelectionBackground(azulBotones);

        // Estilizar encabezado de tabla
        JTableHeader header = tabla.getTableHeader();
        header.setBackground(azulBotones);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("SansSerif", Font.BOLD, 12));

        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.getViewport().setBackground(fondoOscuro);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        // --- BOTONES (SUR) ---
        JPanel pnlBotones = new JPanel();
        pnlBotones.setBackground(fondoOscuro);
        pnlBotones.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        btnListar = new JButton("Actualizar");
        estilizarBoton(btnListar, azulBotones);

        btnAgregar = new JButton("Agregar");
        estilizarBoton(btnAgregar, verdeAgregar);

        btnEliminar = new JButton("Eliminar");
        estilizarBoton(btnEliminar, rojoEliminar);

        pnlBotones.add(btnListar);
        pnlBotones.add(btnAgregar);
        pnlBotones.add(btnEliminar);

        // AGREGAR AL CONTENEDOR
        add(pnlFormulario, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(pnlBotones, BorderLayout.SOUTH);
    }

    // Métodos auxiliares para diseño
    private void estilizarCampo(JTextField campo) {
        campo.setBackground(fondoComponente);
        campo.setForeground(Color.WHITE);
        campo.setCaretColor(Color.WHITE);
        campo.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80)));
    }

    private void estilizarBoton(JButton boton, Color colorFondo) {
        boton.setBackground(colorFondo);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setFont(new Font("SansSerif", Font.BOLD, 12));
        boton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}