package Taller3;

import java.util.ArrayList;
import java.util.LinkedList;

public class Sistema {
    private ArrayList<Monstruo> catalogoMonstruos;
    private ArrayList<Jugador> jugadores;
    private ArrayList<Minijuego> minijuegos;

    private String jugadorActual;
    private boolean[] minijuegoJugado;
    private int[] puntajeMinijuego;
    private boolean[] monstruoUsado;
    private LinkedList<RegistroSesion> historialSesion;
    private int puntajeAcumulado;

    public Sistema() {
        this.catalogoMonstruos = new ArrayList<Monstruo>();
        this.jugadores = new ArrayList<Jugador>();
        this.minijuegos = new ArrayList<Minijuego>();

        this.minijuegos.add(new CarreraCementerio());
        this.minijuegos.add(new CazaCalabazas());
        this.minijuegos.add(new LanzamientoLapidas());
        this.minijuegos.add(new SobrevivirAmanecer());

        this.minijuegoJugado = new boolean[4];
        this.puntajeMinijuego = new int[4];
        this.historialSesion = new LinkedList<RegistroSesion>();
        this.puntajeAcumulado = 0;
    }

    public boolean agregarMonstruo(String[] partes) {
        if (partes == null || partes.length < 6) {
            return false;
        }
        try {
            String tipo = partes[0].trim();
            int vida = Integer.parseInt(partes[1].trim());
            int vel = Integer.parseInt(partes[2].trim());
            int fue = Integer.parseInt(partes[3].trim());
            int res = Integer.parseInt(partes[4].trim());

            if (vida < 1 || vida > 200 || vel < 1 || vel > 100 || fue < 1 || fue > 100 || res < 1 || res > 100) {
                return false;
            }

            if (tipo.equals("Zombi") && partes.length == 6) {
                int mordida = Integer.parseInt(partes[5].trim());
                if (mordida >= 1 && mordida <= 100) {
                    this.catalogoMonstruos.add(new Zombi(vida, vel, fue, res, mordida));
                    return true;
                }
            } else if (tipo.equals("Vampiro") && partes.length == 7) {
                int vuelo = Integer.parseInt(partes[5].trim());
                int sol = Integer.parseInt(partes[6].trim());
                if (vuelo >= 1 && vuelo <= 100 && sol >= 1 && sol <= 100) {
                    this.catalogoMonstruos.add(new Vampiro(vida, vel, fue, res, vuelo, sol));
                    return true;
                }
            } else if (tipo.equals("Momia") && partes.length == 6) {
                int vendajes = Integer.parseInt(partes[5].trim());
                if (vendajes >= 1 && vendajes <= 300) {
                    this.catalogoMonstruos.add(new Momia(vida, vel, fue, res, vendajes));
                    return true;
                }
            } else if (tipo.equals("HombreLobo") && partes.length == 7) {
                int ferocidad = Integer.parseInt(partes[5].trim());
                int luna = Integer.parseInt(partes[6].trim());
                if (ferocidad >= 1 && ferocidad <= 100 && luna >= 1 && luna <= 4) {
                    this.catalogoMonstruos.add(new HombreLobo(vida, vel, fue, res, ferocidad, luna));
                    return true;
                }
            }
        } catch (Exception e) {
            return false;
        }
        return false;
    }

    public boolean agregarJugador(String[] partes) {
        if (partes == null || partes.length != 2) {
            return false;
        }
        try {
            String nombre = partes[0].trim();
            int puntaje = Integer.parseInt(partes[1].trim());
            if (nombre.length() > 0 && !nombre.contains(";") && puntaje >= 0) {
                if (buscarJugador(nombre) == null) {
                    this.jugadores.add(new Jugador(nombre, puntaje));
                    return true;
                }
            }
        } catch (Exception e) {
            return false;
        }
        return false;
    }

    public int getCantidadMonstruos() {
        return this.catalogoMonstruos.size();
    }

    public int getCantidadJugadores() {
        return this.jugadores.size();
    }

    public Jugador buscarJugador(String nombre) {
        for (int i = 0; i < this.jugadores.size(); i++) {
            if (this.jugadores.get(i).getNombre().equalsIgnoreCase(nombre)) {
                return this.jugadores.get(i);
            }
        }
        return null;
    }

    public String iniciarSesion(String nombre) {
        this.jugadorActual = nombre;
        this.minijuegoJugado = new boolean[4];
        this.puntajeMinijuego = new int[4];
        this.monstruoUsado = new boolean[this.catalogoMonstruos.size()];
        this.historialSesion = new LinkedList<RegistroSesion>();
        this.puntajeAcumulado = 0;

        Jugador j = buscarJugador(nombre);
        if (j != null) {
            return "Bienvenido de vuelta, " + j.getNombre() + "! Tu record actual es de " + j.getPuntajeMaximo() + " puntos.";
        }
        return "Bienvenido, " + nombre + "! Es tu primera vez jugando.";
    }

    public String getJugadorActual() {
        return this.jugadorActual;
    }

    public String[] obtenerEstadoMinijuegos() {
        String[] lista = new String[4];
        for (int i = 0; i < 4; i++) {
            Minijuego m = this.minijuegos.get(i);
            if (this.minijuegoJugado[i]) {
                lista[i] = m.getNombre() + " [JUGADO - " + this.puntajeMinijuego[i] + " pts]";
            } else {
                lista[i] = m.getNombre() + " [PENDIENTE]";
            }
        }
        return lista;
    }

    public boolean esMinijuegoJugado(int idx) {
        return this.minijuegoJugado[idx];
    }

    public String getDescripcionMinijuego(int idx) {
        Minijuego m = this.minijuegos.get(idx);
        return m.getNombre() + ": " + m.getDescripcion();
    }

    public ArrayList<Integer> obtenerIndicesMonstruosDisponibles() {
        ArrayList<Integer> disponibles = new ArrayList<Integer>();
        for (int i = 0; i < this.catalogoMonstruos.size(); i++) {
            if (!this.monstruoUsado[i]) {
                disponibles.add(i);
            }
        }
        return disponibles;
    }

    public String obtenerDetalleMonstruo(int idxReal) {
        return this.catalogoMonstruos.get(idxReal).obtenerDetalle();
    }

    public double calcularPotencial(int idxMinijuego, int idxMonstruo) {
        Minijuego mini = this.minijuegos.get(idxMinijuego);
        Monstruo mons = this.catalogoMonstruos.get(idxMonstruo);
        return mini.calcularPotencial(mons);
    }

    public ArrayList<String> obtenerHabilidadesMonstruo(int idxMonstruo) {
        Monstruo m = this.catalogoMonstruos.get(idxMonstruo);
        ArrayList<String> habs = new ArrayList<String>();
        if (m instanceof Mordedor) {
            habs.add("Morder");
        }
        if (m instanceof Volador) {
            habs.add("Volar");
        }
        if (m instanceof Regenerable) {
            habs.add("Regenerarse");
        }
        if (m instanceof Furioso) {
            habs.add("Enfurecerse");
        }
        return habs;
    }

    public String[] ejecutarMinijuego(int idxMinijuego, int idxMonstruo, String habilidadElegida) {
        Minijuego mini = this.minijuegos.get(idxMinijuego);
        Monstruo mons = this.catalogoMonstruos.get(idxMonstruo);

        double potencial = mini.calcularPotencial(mons);
        String fraseHabilidad = "";
        double multiplicador = 1.0;
        String estadoEfecto = "";

        if (!habilidadElegida.equals("Ninguna")) {
            if (habilidadElegida.equals("Morder") && mons instanceof Mordedor) {
                fraseHabilidad = ((Mordedor) mons).morder();
            } else if (habilidadElegida.equals("Volar") && mons instanceof Volador) {
                fraseHabilidad = ((Volador) mons).volar();
            } else if (habilidadElegida.equals("Regenerarse") && mons instanceof Regenerable) {
                fraseHabilidad = ((Regenerable) mons).regenerarse();
            } else if (habilidadElegida.equals("Enfurecerse") && mons instanceof Furioso) {
                fraseHabilidad = ((Furioso) mons).enfurecerse();
            }

            if (habilidadElegida.equals(mini.getHabilidadPremiada())) {
                multiplicador = 1.5;
                estadoEfecto = "La habilidad fue efectiva! Puntaje x1.5";
            } else {
                estadoEfecto = "La habilidad no tuvo efecto en este minijuego.";
            }
        }

        int puntaje = (int) Math.round(potencial * 10.0 * multiplicador);

        this.minijuegoJugado[idxMinijuego] = true;
        this.puntajeMinijuego[idxMinijuego] = puntaje;
        this.monstruoUsado[idxMonstruo] = true;
        this.puntajeAcumulado += puntaje;

        this.historialSesion.add(new RegistroSesion(mini.getNombre(), mons.getTipo(), habilidadElegida, puntaje));

        return new String[] { fraseHabilidad, estadoEfecto, String.valueOf(puntaje) };
    }

    public ArrayList<String> obtenerCatalogoCompleto() {
        ArrayList<String> lineas = new ArrayList<String>();
        for (int i = 0; i < this.catalogoMonstruos.size(); i++) {
            Monstruo m = this.catalogoMonstruos.get(i);
            String estado = this.monstruoUsado[i] ? "[USADO]" : "[DISPONIBLE]";
            lineas.add((i + 1) + ") " + m.obtenerDetalle() + " | Habilidades: " + m.obtenerHabilidadesTexto() + " " + estado);
        }
        return lineas;
    }

    public ArrayList<String> obtenerHistorialSesion() {
        ArrayList<String> lineas = new ArrayList<String>();
        for (int i = 0; i < this.historialSesion.size(); i++) {
            RegistroSesion r = this.historialSesion.get(i);
            lineas.add((i + 1) + ". " + r.getNombreMinijuego() + " | " + r.getTipoMonstruo()
                    + " | Habilidad: " + r.getHabilidadUsada() + " | " + r.getPuntaje() + " pts");
        }
        return lineas;
    }

    public int getPuntajeAcumulado() {
        return this.puntajeAcumulado;
    }

    public ArrayList<String> obtenerRankingOrdenado() {
        int n = this.jugadores.size();
        Jugador[] copia = new Jugador[n];
        for (int i = 0; i < n; i++) {
            copia[i] = this.jugadores.get(i);
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                boolean intercambiar = false;
                if (copia[j].getPuntajeMaximo() < copia[j + 1].getPuntajeMaximo()) {
                    intercambiar = true;
                } else if (copia[j].getPuntajeMaximo() == copia[j + 1].getPuntajeMaximo()) {
                    if (copia[j].getNombre().compareToIgnoreCase(copia[j + 1].getNombre()) > 0) {
                        intercambiar = true;
                    }
                }
                if (intercambiar) {
                    Jugador temp = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = temp;
                }
            }
        }

        ArrayList<String> ranking = new ArrayList<String>();
        for (int i = 0; i < n; i++) {
            ranking.add((i + 1) + ". " + copia[i].getNombre() + " - " + copia[i].getPuntajeMaximo() + " pts");
        }
        return ranking;
    }

    public String[] finalizarSesion() {
        boolean jugoAlMenosUno = this.historialSesion.size() > 0;
        String mensajeResultado = "";

        if (!jugoAlMenosUno) {
            mensajeResultado = "No jugaste ningun minijuego, no se guardo registro.";
        } else {
            Jugador j = buscarJugador(this.jugadorActual);
            if (j == null) {
                this.jugadores.add(new Jugador(this.jugadorActual, this.puntajeAcumulado));
                mensajeResultado = "Sesion terminada. Puntaje total: " + this.puntajeAcumulado
                        + " puntos.\nNuevo registro creado en el ranking!";
            } else if (this.puntajeAcumulado > j.getPuntajeMaximo()) {
                j.setPuntajeMaximo(this.puntajeAcumulado);
                mensajeResultado = "Sesion terminada. Puntaje total: " + this.puntajeAcumulado
                        + " puntos.\nFelicitaciones! Superaste tu record anterior!";
            } else {
                mensajeResultado = "Sesion terminada. Puntaje total: " + this.puntajeAcumulado
                        + " puntos.\nNo superaste tu record (" + j.getPuntajeMaximo() + "). Suerte para la proxima!";
            }
        }

        return new String[] { jugoAlMenosUno ? "SI" : "NO", mensajeResultado };
    }

    public ArrayList<String> obtenerLineasRegistros() {
        ArrayList<String> lineas = new ArrayList<String>();
        for (int i = 0; i < this.jugadores.size(); i++) {
            Jugador j = this.jugadores.get(i);
            lineas.add(j.getNombre() + ";" + j.getPuntajeMaximo());
        }
        return lineas;
    }
}