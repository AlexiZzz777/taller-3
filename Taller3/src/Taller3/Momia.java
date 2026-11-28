package Taller3;

public class Momia extends Monstruo implements Regenerable, Furioso {
    private int longitudVendajes;

    public Momia(int vida, int velocidad, int fuerza, int resistencia, int longitudVendajes) {
        super("Momia", vida, velocidad, fuerza, resistencia);
        this.longitudVendajes = longitudVendajes;
    }

    public int getLongitudVendajes() {
        return this.longitudVendajes;
    }

    @Override
    public String regenerarse() {
        return "La Momia envuelve sus heridas con vendajes ancestrales!";
    }

    @Override
    public String enfurecerse() {
        return "La Momia desata una maldicion milenaria llena de furia!";
    }

    @Override
    public double aceptar(VisitorMinijuego visitor) {
        return visitor.visitar(this);
    }

    @Override
    public String obtenerDetalle() {
        return "Momia      | Vida " + getVida() + " | Vel " + getVelocidad()
                + " | Fue " + getFuerza() + " | Res " + getResistencia()
                + " | Vendajes " + this.longitudVendajes;
    }

    @Override
    public String obtenerHabilidadesTexto() {
        return "Regenerarse, Enfurecerse";
    }
}