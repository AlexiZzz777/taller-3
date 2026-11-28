package Taller3;

public class RegistroSesion {
    private String nombreMinijuego;
    private String tipoMonstruo;
    private String habilidadUsada;
    private int puntaje;

    public RegistroSesion(String nombreMinijuego, String tipoMonstruo, String habilidadUsada, int puntaje) {
        this.nombreMinijuego = nombreMinijuego;
        this.tipoMonstruo = tipoMonstruo;
        this.habilidadUsada = habilidadUsada;
        this.puntaje = puntaje;
    }

    public String getNombreMinijuego() {
        return this.nombreMinijuego;
    }

    public String getTipoMonstruo() {
        return this.tipoMonstruo;
    }

    public String getHabilidadUsada() {
        return this.habilidadUsada;
    }

    public int getPuntaje() {
        return this.puntaje;
    }
}