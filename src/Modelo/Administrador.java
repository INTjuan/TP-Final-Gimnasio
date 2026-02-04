package Modelo;

import java.util.ArrayList;

public class Administrador extends Usuario {

    private static ArrayList<Cliente> listaClientes;

    public Administrador(String idUsuario, String contrasena, String nombre) {
        super(idUsuario, contrasena, nombre);
    }

    public void agregarClases(Cliente cliente, int cantidad){
        cliente.agregarClases(cantidad);
    }

    public Cliente nuevoCliente(String idUsuario, String contrasena, String nombre){
        Cliente cliente = new Cliente(idUsuario, contrasena, nombre);
        return cliente;
    }

    public Entrenador nuevoEntrenador(String idUsuario, String contrasena, String nombre){
        Entrenador entrenador = new Entrenador(idUsuario, contrasena, nombre);
        return entrenador;
    }

    //Ver historial de rutinas de cliente
    public ArrayList<Rutinas> verHistorialRutina (Cliente cliente){
        return cliente.getListaRutinas();
    }

}
