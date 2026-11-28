package Taller3;

public interface Minijuego extends VisitorMinijuego {
    String getNombre();
    String getDescripcion();
    String getHabilidadPremiada();
    double calcularPotencial(Monstruo monstruo);
}