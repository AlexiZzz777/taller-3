# Taller 03 - Spooky Season

Aplicación de consola desarrollada en Java que recrea diferentes minijuegos con temática de Halloween, en los que los participantes pueden convertirse en monstruos como zombis, vampiros, momias u hombres lobo, aprovechar sus habilidades especiales y competir para alcanzar el primer lugar en el ranking histórico.

## Integrantes
* Diego Cortes - 22.376.295-6 - ICCI
* Benjamin Araya - 22.250.820-7 - ICCI

## Estructura del Proyecto
* **Paquete:** `Taller3`
* **Clases principales:**
  * `Main`: Maneja la entrada y salida por consola, menús interactivos, lectura de archivos `.txt` y guardado persistente.
  * `Sistema`: Gestiona la lógica del juego, validaciones de rangos, colecciones (`ArrayList` y `LinkedList`), sesiones, cálculo de puntajes y ordenamiento del ranking.
  * `Monstruo` (`Zombi`, `Vampiro`, `Momia`, `HombreLobo`): Jerarquía de clases que modela los monstruos y sus atributos.
  * `Minijuego` (`CarreraCementerio`, `CazaCalabazas`, `LanzamientoLapidas`, `SobrevivirAmanecer`) y `VisitorMinijuego`: Implementan las fórmulas de potencial mediante el patrón Visitor.
  * `Mordedor`, `Volador`, `Regenerable`, `Furioso`: Interfaces de habilidades especiales.
  * `Jugador` y `RegistroSesion`: Modelos para el historial de partidas y récords históricos.
