package Modelo;

import java.util.ArrayList;

public class Entrenador extends Usuario {

    private ArrayList<Rutinas> listaRutinas;
    private static ArrayList<Ejercicios> listaDeEjerciciosGeneral;
    private static ArrayList<Cliente> listaClientes;

    public Entrenador(String idUsuario, String contrasena, String nombre){
        super(idUsuario, contrasena, nombre);
    }


    public ArrayList<Rutinas> getListaRutinas() {
        return listaRutinas;
    }


    public void setListaRutinas(ArrayList<Rutinas> listaRutinas) {
        this.listaRutinas = listaRutinas;
    }

    //crea Rutinas
    public Rutinas nuevaRutina(ArrayList<Ejercicios> listaEjercicios) {
       Rutinas rutina = new Rutinas(listaEjercicios);
       return rutina;
    }

    //Crea Ejercicios
    public void nuevoEjercicio(String nombre, String descripcion, String idEjercicio){
        Ejercicios NuevoEjercicio = new Ejercicios(nombre, descripcion, idEjercicio);
        listaDeEjerciciosGeneral.add(NuevoEjercicio);
    }

    //Agrega ejercicio a lista de rutinas
    public void agregaEjercicioRutina (Rutinas rutina, Ejercicios ejercicio) {
        rutina.AgregarEjercicio(ejercicio);
    }

    //crea Cliente
    public Cliente nuevoCliente(String idUsuario, String contrasena, String nombre){
        Cliente cliente = new Cliente(idUsuario, contrasena, nombre);
        return cliente;
    }

    //Da rutinas al cliente
    public void DarRutina (Cliente cliente, Rutinas rutina){
        cliente.setRutinaActiva(rutina);
    }

    //Ver historial de rutinas de cliente
    public ArrayList<Rutinas> verHistorialRutina (Cliente cliente){
        return cliente.getListaRutinas();
    }
}
