package Taller3;

public class HombreLobo extends Monstruo implements Mordedor, Furioso {
    private int ferocidad;
    private int faseLunar;

    public HombreLobo(int vida, int velocidad, int fuerza, int resistencia, int ferocidad, int faseLunar) {
        super("HombreLobo", vida, velocidad, fuerza, resistencia);
        this.ferocidad = ferocidad;
        this.faseLunar = faseLunar;
    }

    public int getFerocidad() {
        return this.ferocidad;
    }

    public int getFaseLunar() {
        return this.faseLunar;
    }

    @Override
    public String morder() {
        return "El Hombre Lobo ataca con una mordida salvaje!";
    }

    @Override
    public String enfurecerse() {
        return "El Hombre Lobo aulla a la luna y entra en frenesi!";
    }

    @Override
    public double aceptar(VisitorMinijuego visitor) {
        return visitor.visitar(this);
    }

    @Override
    public String obtenerDetalle() {
        return "HombreLobo | Vida " + getVida() + " | Vel " + getVelocidad()
                + " | Fue " + getFuerza() + " | Res " + getResistencia()
                + " | Ferocidad " + this.ferocidad + " | Luna " + this.faseLunar;
    }

    @Override
    public String obtenerHabilidadesTexto() {
        return "Morder, Enfurecerse";
    }
}