package model;

import java.io.Serializable;
import java.util.Objects;

public class Carrera implements Comparable<Carrera>, Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private int idCarrera; 
    private String nombre; 
    private Universidad universidad;

    public Carrera(int idCarrera, String nombre, Universidad universidad) {
        this.idCarrera = idCarrera;
        this.nombre = nombre;
        this.universidad = universidad;
    }
    
    public Carrera(int idCarrera, String nombre) {
    this(idCarrera, nombre, new Universidad(1, "Sin asignar"));
    }

    public Carrera(int idCarrera, Universidad universidad) {
        this(idCarrera, "Sin nombre", universidad);
    }

    public void setIdCarrera(int idCarrera) {
        this.idCarrera = idCarrera;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setUniversidad(Universidad universidad) {
        this.universidad = universidad;
    }

    public int getIdCarrera() {
        return idCarrera;
    }

    public String getNombre() {
        return nombre;
    }

    public Universidad getUniversidad() {
        return universidad;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCarrera);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Carrera other = (Carrera) obj;
        return this.idCarrera == other.idCarrera;
    }

    @Override
    public String toString() {
        return "Carrera{" + "idCarrera=" + idCarrera + ", nombre=" + nombre + ", universidad=" + universidad + '}';
    }
    
    @Override
    public int compareTo(Carrera otra) {
        return this.nombre.compareToIgnoreCase(otra.nombre);
    }
}
