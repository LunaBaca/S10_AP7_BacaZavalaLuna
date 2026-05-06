package org.modelo; // Cambiado para que coincida con tu carpeta física

public class usuario {
    private int id;
    private String nombre;
    private String correo;

    public usuario() {}

    // Constructor con parámetros (opcional, pero muy útil para el DAO)
    public usuario(int id, String nombre, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}