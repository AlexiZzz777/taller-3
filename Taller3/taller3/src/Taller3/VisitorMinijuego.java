package Taller3;

public interface VisitorMinijuego {
    double visitar(Zombi zombi);
    double visitar(Vampiro vampiro);
    double visitar(Momia momia);
    double visitar(HombreLobo hombreLobo);
}