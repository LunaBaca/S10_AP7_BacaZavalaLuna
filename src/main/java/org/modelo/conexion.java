package org.modelo;

import java.sql.Connection;
import java.sql.DriverManager;

public class conexion {
    Connection con;

    public Connection getConnection() {
        String url = "jdbc:mysql://localhost:3306/usuarios?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        String user = "root";
        String pass = "luna123";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.err.println("Error de conexión: " + e);
        }
        return con;
    } // Esta llave cierra el método getConnection
} // <--- ESTA ES LA QUE TE FALTA (cierra la clase conexion)