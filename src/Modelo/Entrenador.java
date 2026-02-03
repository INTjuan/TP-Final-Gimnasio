package Modelo;

import java.util.ArrayList;

public class Entrenador extends Usuario {

    private ArrayList<Rutinas> listaRutinas;
    private static ArrayList<Ejercicios> listaDeEjerciciosGeneral;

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

    //crea Cliente
    public Cliente nuevoCliente(String idUsuario, String contrasena, String nombre){
        Cliente cliente = new Cliente(idUsuario, contrasena, nombre);
        return cliente;
    }
}
