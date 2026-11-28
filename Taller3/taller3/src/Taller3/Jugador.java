package Taller3;

public class Jugador {
    private String nombre;
    private int puntajeMaximo;

    public Jugador(String nombre, int puntajeMaximo) {
        this.nombre = nombre;
        this.puntajeMaximo = puntajeMaximo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public int getPuntajeMaximo() {
        return this.puntajeMaximo;
    }

    public void setPuntajeMaximo(int puntajeMaximo) {
        this.puntajeMaximo = puntajeMaximo;
    }
}