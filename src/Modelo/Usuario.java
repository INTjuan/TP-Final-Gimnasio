package Modelo;

public abstract class Usuario {
    private String nombre;
    private String contrasena;
    private String idUsuario;

    public Usuario() {

    }

    public String getNombre() {
        return nombre;
    }

    public Usuario(String idUsuario, String contrasena, String nombre) {
        this.idUsuario = idUsuario;
        this.contrasena = contrasena;
        this.nombre = nombre;
    }
}
