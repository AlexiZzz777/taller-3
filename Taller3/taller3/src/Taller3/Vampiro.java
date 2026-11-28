package Taller3;

public class Vampiro extends Monstruo implements Mordedor, Volador {
    private int velocidadDeVuelo;
    private int resistenciaAlSol;

    public Vampiro(int vida, int velocidad, int fuerza, int resistencia, int velocidadDeVuelo, int resistenciaAlSol) {
        super("Vampiro", vida, velocidad, fuerza, resistencia);
        this.velocidadDeVuelo = velocidadDeVuelo;
        this.resistenciaAlSol = resistenciaAlSol;
    }

    public int getVelocidadDeVuelo() {
        return this.velocidadDeVuelo;
    }

    public int getResistenciaAlSol() {
        return this.resistenciaAlSol;
    }

    @Override
    public String morder() {
        return "El Vampiro clava sus colmillos afilados!";
    }

    @Override
    public String volar() {
        return "El Vampiro despliega su capa y alza el vuelo a gran velocidad!";
    }

    @Override
    public double aceptar(VisitorMinijuego visitor) {
        return visitor.visitar(this);
    }

    @Override
    public String obtenerDetalle() {
        return "Vampiro    | Vida " + getVida() + " | Vel " + getVelocidad()
                + " | Fue " + getFuerza() + " | Res " + getResistencia()
                + " | Vuelo " + this.velocidadDeVuelo + " | Sol " + this.resistenciaAlSol;
    }

    @Override
    public String obtenerHabilidadesTexto() {
        return "Morder, Volar";
    }
}