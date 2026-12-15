package persistence;

import java.util.Comparator;
import model.Persona;

public class ComparadorPorEdad implements Comparator<Persona> {

    @Override
    public int compare(Persona p1, Persona p2) {
        return Integer.compare(p1.getEdad(), p2.getEdad());
    }
}