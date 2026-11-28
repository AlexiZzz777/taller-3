package Taller3;

public abstract class Monstruo {
    private String tipo;
    private int vida;
    private int velocidad;
    private int fuerza;
    private int resistencia;

    public Monstruo(String tipo, int vida, int velocidad, int fuerza, int resistencia) {
        this.tipo = tipo;
        this.vida = vida;
        this.velocidad = velocidad;
        this.fuerza = fuerza;
        this.resistencia = resistencia;
    }

    public String getTipo() {
        return this.tipo;
    }

    public int getVida() {
        return this.vida;
    }

    public int getVelocidad() {
        return this.velocidad;
    }

    public int getFuerza() {
        return this.fuerza;
    }

    public int getResistencia() {
        return this.resistencia;
    }

    public abstract double aceptar(VisitorMinijuego visitor);

    public abstract String obtenerDetalle();

    public abstract String obtenerHabilidadesTexto();
}