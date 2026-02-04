package Modelo;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Cliente extends Usuario {
    private ArrayList<Rutinas> listaRutinas;
    private Rutinas rutinaActiva;
    private int clases;

    public Cliente(String idUsuario, String contrasena, String nombre){
        super(idUsuario, contrasena, nombre);
        clases = 1;
    }

    public Rutinas getRutinaActiva() {
        return rutinaActiva;
    }

    public ArrayList<Rutinas> getListaRutinas() {
        return listaRutinas;
    }

    public int getClases() {
        return clases;
    }

    public void setClases(int clases) {
        this.clases = clases;
    }

    public void agregarClases (int clases) {
        this.clases += clases;
    }

    public void finalizarClase (int clases) {
        this.clases -= clases;
    }

    public void setRutinaActiva(Rutinas rutina){
        if (rutinaActiva != null) {
            listaRutinas.add(this.rutinaActiva);
        }
        this.rutinaActiva = rutina;
    }



}
