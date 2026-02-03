package Modelo;

public class Ejercicios {
    private String nombre;
    private String descripcion;
    private float peso;
    private int repeticiones;
    private String idEjercicio;

    public Ejercicios(String nombre, String descripcion, String idEjercicio) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.idEjercicio = idEjercicio;
    }

    public void setRepeticiones(int repeticiones) {
        this.repeticiones = repeticiones;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }
}
