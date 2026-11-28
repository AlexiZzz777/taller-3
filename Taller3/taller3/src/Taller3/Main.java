// Diego Cortes - 22.376.295-6 - ICCI
// Benjamin Araya - 22.250.820-7 - ICCI

package Taller3;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Sistema sistema = new Sistema();

        System.out.println("Cargando archivos...");
        if (!cargarMonstruos(sistema)) {
            System.out.println("[!] Error critico: Monstruos.txt no existe o no tiene monstruos validos. Cerrando programa.");
            return;
        }
        cargarRegistros(sistema);

        Scanner sc = new Scanner(System.in);
        boolean apagarPrograma = false;

        while (!apagarPrograma) {
            iniciarPantallaUsuario(sc, sistema);
            apagarPrograma = ejecutarMenuPrincipal(sc, sistema);
        }

        sc.close();
    }

    public static boolean cargarMonstruos(Sistema sistema) {
        File archivo = new File("Monstruos.txt");
        if (!archivo.exists()) {
            return false;
        }

        try {
            Scanner lector = new Scanner(archivo);
            int numLinea = 0;
            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                numLinea++;
                String lineaLimpia = linea.trim();

                if (lineaLimpia.length() > 0) {
                    String[] partes = lineaLimpia.split(";", -1);
                    boolean valido = sistema.agregarMonstruo(partes);
                    if (!valido) {
                        System.out.println(" [!] Linea " + numLinea + " descartada de Monstruos.txt: " + linea);
                    }
                }
            }
            lector.close();
        } catch (FileNotFoundException e) {
            return false;
        }

        System.out.println(" > " + sistema.getCantidadMonstruos() + " monstruos cargados desde Monstruos.txt");
        return sistema.getCantidadMonstruos() > 0;
    }

    public static void cargarRegistros(Sistema sistema) {
        File archivo = new File("Registros.txt");
        if (!archivo.exists()) {
            System.out.println(" > Registros.txt no encontrado. Se creara al guardar.");
            return;
        }

        try {
            Scanner lector = new Scanner(archivo);
            int numLinea = 0;
            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                numLinea++;
                String lineaLimpia = linea.trim();

                if (lineaLimpia.length() > 0) {
                    String[] partes = lineaLimpia.split(";", -1);
                    boolean valido = sistema.agregarJugador(partes);
                    if (!valido) {
                        System.out.println(" [!] Linea " + numLinea + " descartada de Registros.txt: " + linea);
                    }
                }
            }
            lector.close();
        } catch (FileNotFoundException e) {
            System.out.println(" > No se pudo abrir Registros.txt.");
        }

        System.out.println(" > " + sistema.getCantidadJugadores() + " jugadores cargados desde Registros.txt");
    }

    public static void guardarRegistros(Sistema sistema) {
        try {
            BufferedWriter escritor = new BufferedWriter(new FileWriter("Registros.txt"));
            ArrayList<String> lineas = sistema.obtenerLineasRegistros();
            for (int i = 0; i < lineas.size(); i++) {
                escritor.write(lineas.get(i));
                escritor.newLine();
            }
            escritor.close();
            System.out.println("Registros guardados en Registros.txt.");
        } catch (IOException e) {
            System.out.println("[!] Error al guardar Registros.txt: " + e.getMessage());
        }
    }

    public static void iniciarPantallaUsuario(Scanner sc, Sistema sistema) {
        System.out.println("\nSPOOKY SEASON");
        String nombre = "";
        boolean valido = false;

        while (!valido) {
            System.out.print("Ingrese su nombre de usuario: ");
            nombre = sc.nextLine().trim();

            if (nombre.length() == 0) {
                System.out.println("[!] El nombre no puede estar vacio.");
            } else if (nombre.contains(";")) {
                System.out.println("[!] El nombre no puede contener el caracter ';'.");
            } else {
                valido = true;
            }
        }

        String bienvenida = sistema.iniciarSesion(nombre);
        System.out.println("\n" + bienvenida);
    }

    public static boolean ejecutarMenuPrincipal(Scanner sc, Sistema sistema) {
        boolean terminarSesion = false;
        boolean salirPrograma = false;
        int opcion;

        do {
            System.out.println("\nMENU PRINCIPAL (" + sistema.getJugadorActual() + ")");
            System.out.println("1) Jugar un minijuego");
            System.out.println("2) Ver catalogo de monstruos");
            System.out.println("3) Ver historial de la sesion");
            System.out.println("4) Ver ranking de jugadores");
            System.out.println("5) Terminar sesion");
            System.out.println("6) Salir");
            System.out.print("> ");

            opcion = leerEntero(sc);

            switch (opcion) {
                case 1:
                    flujoJugarMinijuego(sc, sistema);
                    break;
                case 2:
                    mostrarCatalogo(sistema);
                    break;
                case 3:
                    mostrarHistorial(sistema);
                    break;
                case 4:
                    mostrarRanking(sistema);
                    break;
                case 5:
                    cerrarYGuardarSesion(sistema);
                    terminarSesion = true;
                    break;
                case 6:
                    cerrarYGuardarSesion(sistema);
                    terminarSesion = true;
                    salirPrograma = true;
                    System.out.println("Hasta luego!!");
                    break;
                default:
                    System.out.println("[!] Opcion invalida. Ingrese un numero entre 1 y 6.");
            }
        } while (!terminarSesion);

        return salirPrograma;
    }

    public static void flujoJugarMinijuego(Scanner sc, Sistema sistema) {
        ArrayList<Integer> disponibles = sistema.obtenerIndicesMonstruosDisponibles();
        if (disponibles.size() == 0) {
            System.out.println("[!] No quedan monstruos disponibles en esta sesion.");
            return;
        }

        int idxMinijuego = -1;
        boolean minijuegoElegido = false;

        while (!minijuegoElegido) {
            System.out.println("\nMINIJUEGOS");
            String[] estados = sistema.obtenerEstadoMinijuegos();
            for (int i = 0; i < 4; i++) {
                System.out.println((i + 1) + ") " + estados[i]);
            }
            System.out.println("0) Volver");
            System.out.print("> ");

            int op = leerEntero(sc);
            if (op == 0) {
                return;
            } else if (op >= 1 && op <= 4) {
                if (sistema.esMinijuegoJugado(op - 1)) {
                    System.out.println("[!] Ya jugaste ese minijuego en esta sesion.");
                } else {
                    idxMinijuego = op - 1;
                    minijuegoElegido = true;
                }
            } else {
                System.out.println("[!] Opcion fuera de rango. Intente nuevamente.");
            }
        }

        System.out.println("\n" + sistema.getDescripcionMinijuego(idxMinijuego));

        int idxMonstruoReal = -1;
        boolean monstruoElegido = false;

        while (!monstruoElegido) {
            System.out.println("\nElige el monstruo en el que te transformaras:");
            for (int i = 0; i < disponibles.size(); i++) {
                int idxReal = disponibles.get(i);
                System.out.println((i + 1) + ") " + sistema.obtenerDetalleMonstruo(idxReal));
            }
            System.out.println("0) Volver");
            System.out.print("> ");

            int op = leerEntero(sc);
            if (op == 0) {
                return;
            } else if (op >= 1 && op <= disponibles.size()) {
                idxMonstruoReal = disponibles.get(op - 1);
                monstruoElegido = true;
            } else {
                System.out.println("[!] Opcion fuera de rango. Intente nuevamente.");
            }
        }

        double potencial = sistema.calcularPotencial(idxMinijuego, idxMonstruoReal);
        System.out.println("\nTe comes un dulce de dudosa procedencia...");
        System.out.printf("Potencial para el minijuego: %.2f\n", potencial);

        ArrayList<String> habilidades = sistema.obtenerHabilidadesMonstruo(idxMonstruoReal);
        String habilidadElegida = "Ninguna";
        boolean habilidadResuelta = false;

        while (!habilidadResuelta) {
            System.out.println("\nQuieres usar una habilidad?");
            for (int i = 0; i < habilidades.size(); i++) {
                System.out.println((i + 1) + ") " + habilidades.get(i));
            }
            System.out.println("0) No usar habilidad");
            System.out.print("> ");

            int op = leerEntero(sc);
            if (op == 0) {
                habilidadElegida = "Ninguna";
                habilidadResuelta = true;
            } else if (op >= 1 && op <= habilidades.size()) {
                habilidadElegida = habilidades.get(op - 1);
                habilidadResuelta = true;
            } else {
                System.out.println("[!] Opcion fuera de rango. Intente nuevamente.");
            }
        }

        String[] resultado = sistema.ejecutarMinijuego(idxMinijuego, idxMonstruoReal, habilidadElegida);
        if (resultado[0].length() > 0) {
            System.out.println("\n" + resultado[0]);
            System.out.println(resultado[1]);
        }
        System.out.println("\n>> Puntaje obtenido: " + resultado[2] + " puntos");
    }

    public static void mostrarCatalogo(Sistema sistema) {
        System.out.println("\nCATALOGO DE MONSTRUOS");
        ArrayList<String> lineas = sistema.obtenerCatalogoCompleto();
        for (int i = 0; i < lineas.size(); i++) {
            System.out.println(lineas.get(i));
        }
    }

    public static void mostrarHistorial(Sistema sistema) {
        System.out.println("\nHISTORIAL DE LA SESION");
        ArrayList<String> lineas = sistema.obtenerHistorialSesion();
        if (lineas.size() == 0) {
            System.out.println("Aun no has jugado ningun minijuego en esta sesion.");
        } else {
            for (int i = 0; i < lineas.size(); i++) {
                System.out.println(lineas.get(i));
            }
            System.out.println("Puntaje acumulado: " + sistema.getPuntajeAcumulado() + " pts");
        }
    }

    public static void mostrarRanking(Sistema sistema) {
        System.out.println("\nRANKING DE JUGADORES");
        ArrayList<String> ranking = sistema.obtenerRankingOrdenado();
        if (ranking.size() == 0) {
            System.out.println("No hay jugadores registrados todavia.");
        } else {
            for (int i = 0; i < ranking.size(); i++) {
                System.out.println(ranking.get(i));
            }
        }
    }

    public static void cerrarYGuardarSesion(Sistema sistema) {
        String[] res = sistema.finalizarSesion();
        System.out.println("\n" + res[1]);
        if (res[0].equals("SI")) {
            guardarRegistros(sistema);
        }
    }

    public static int leerEntero(Scanner sc) {
        String entrada = sc.nextLine().trim();
        if (entrada.length() == 0) {
            return -1;
        }
        try {
            return Integer.parseInt(entrada);
        } catch (Exception e) {
            return -1;
        }
    }
}