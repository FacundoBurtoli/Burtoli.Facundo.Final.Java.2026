package persistence;

import java.util.Comparator;
import model.Persona;

public class ComparadorPorApellido implements Comparator<Persona> {

    @Override
    public int compare(Persona p1, Persona p2) {
        return p1.getApellido().compareToIgnoreCase(p2.getApellido());
    }
}
