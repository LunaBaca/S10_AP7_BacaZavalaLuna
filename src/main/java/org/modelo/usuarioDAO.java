package org.modelo; // Ajustado a tu carpeta física

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class usuarioDAO {
    // Usamos la clase conexion que ya está en el mismo paquete
    conexion conectar = new conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List<usuario> listar() {
        List<usuario> datos = new ArrayList<>();
        String sql = "SELECT * FROM usuario";
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                usuario u = new usuario();
                u.setId(rs.getInt("id"));
                u.setNombre(rs.getString("nombre"));
                u.setCorreo(rs.getString("correo"));
                datos.add(u);
            }
        } catch (Exception e) {
            System.err.println("Error al listar: " + e);
        }
        return datos;
    }

    public int agregar(usuario u) {
        String sql = "INSERT INTO usuario(nombre, correo) VALUES(?,?)";
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            return ps.executeUpdate();
        } catch (Exception e) {
            System.err.println("Error al agregar: " + e);
            return 0;
        }
    }

    public void eliminar(int id) {
        // Mejorado usando parámetros (?) para evitar inyección SQL
        String sql = "DELETE FROM usuario WHERE id = ?";
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.err.println("Error al eliminar: " + e);
        }
    }
}