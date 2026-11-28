package Taller3;

public class Zombi extends Monstruo implements Mordedor, Regenerable {
    private int fuerzaDeMordida;

    public Zombi(int vida, int velocidad, int fuerza, int resistencia, int fuerzaDeMordida) {
        super("Zombi", vida, velocidad, fuerza, resistencia);
        this.fuerzaDeMordida = fuerzaDeMordida;
    }

    public int getFuerzaDeMordida() {
        return this.fuerzaDeMordida;
    }

    @Override
    public String morder() {
        return "El Zombi lanza una mordida feroz con toda su mandibula!";
    }

    @Override
    public String regenerarse() {
        return "El Zombi recompone sus tejidos lentamente!";
    }

    @Override
    public double aceptar(VisitorMinijuego visitor) {
        return visitor.visitar(this);
    }

    @Override
    public String obtenerDetalle() {
        return "Zombi      | Vida " + getVida() + " | Vel " + getVelocidad()
                + " | Fue " + getFuerza() + " | Res " + getResistencia()
                + " | Mordida " + this.fuerzaDeMordida;
    }

    @Override
    public String obtenerHabilidadesTexto() {
        return "Morder, Regenerarse";
    }
}