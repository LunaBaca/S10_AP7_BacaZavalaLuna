package org.example;

import org.vista.VistaUsuario;
import org.controlador.ControladorUsuario;

public class Main {
    public static void main(String[] args) {
        VistaUsuario vista = new VistaUsuario();
        ControladorUsuario controlador = new ControladorUsuario(vista);

        vista.setVisible(true);
        vista.setLocationRelativeTo(null);

        // Esto intentará conectar a tu Docker 'luna' inmediatamente
        controlador.listar();
    }
}