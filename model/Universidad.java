package model;

import java.io.Serializable;
import java.util.Objects;

public class Universidad implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    private int idUniversidad; 
    private String nombreCompleto; 
    private String sigla;

    public Universidad(int idUniversidad, String nombreCompleto, String sigla) {
        this.idUniversidad = idUniversidad;
        this.nombreCompleto = nombreCompleto;
        this.sigla = sigla;
    }
    
    public Universidad(int idUniversidad, String nombreCompleto) {
        this(idUniversidad, nombreCompleto, "S/A");
    }
    
    public Universidad(String nombreCompleto, String sigla) {
        this(1, nombreCompleto, sigla);
    }

    public int getIdUniversidad() {
        return idUniversidad;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getSigla() {
        return sigla;
    }

    public void setIdUniversidad(int idUniversidad) {
        this.idUniversidad = idUniversidad;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUniversidad);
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
        final Universidad other = (Universidad) obj;
        return this.idUniversidad == other.idUniversidad;
    }

    @Override
    public String toString() {
        return "Universidad{" + "idUniversidad=" + idUniversidad + ", nombreCompleto=" + nombreCompleto + ", sigla=" + sigla + '}';
    }
    
    
    
    
    
}
