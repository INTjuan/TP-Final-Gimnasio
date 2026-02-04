package Modelo;

import java.util.ArrayList;

public class Rutinas {
    private ArrayList<Ejercicios> listaEjercicios;

    public Rutinas(ArrayList<Ejercicios> listaEjercicios) {
        this.listaEjercicios = listaEjercicios;
    }

    public void AgregarEjercicio(Ejercicios ejecicio){
        listaEjercicios.add(ejecicio);
    }
}
