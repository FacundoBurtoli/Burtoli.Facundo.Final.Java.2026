package model;

import java.time.LocalDate;

public class Estudiante extends Persona{
    
    private int legajoEst; 
    private Carrera carrera; 
    private double promedio; 
    private int cantMateriasAprobadas;

    public Estudiante(int legajoEst, Carrera carrera, double promedio, int cantMateriasAprobadas, int dni, String nombre, String apellido, String email, String telefono, LocalDate fechaNacimiento, Genero genero, EstadoCivil estadoCivil) {
        validarLegajo(legajoEst);
        validarPromedio(promedio);
        validarMaterias(cantMateriasAprobadas);
        if (carrera == null) throw new IllegalArgumentException("La carrera no puede ser nula.");
        super(dni, nombre, apellido, email, telefono, fechaNacimiento, genero, estadoCivil);
        this.legajoEst = legajoEst;
        this.carrera = carrera;
        this.promedio = promedio;
        this.cantMateriasAprobadas = cantMateriasAprobadas;
    }

    public Estudiante(int legajoEst, Carrera carrera, double promedio, int dni, String nombre, String apellido, String email, String telefono, LocalDate fechaNacimiento, Genero genero, EstadoCivil estadoCivil) {
        validarLegajo(legajoEst);
        validarPromedio(promedio);
        validarDni(dni);
        validarTexto(nombre, "nombre");
        validarTexto(apellido, "apellido");
        validarEmail(email);
        validarTelefono(telefono);
        validarFechaNacimiento(fechaNacimiento);
        this(legajoEst, carrera, promedio, 0, dni, nombre, apellido, email, telefono, fechaNacimiento, genero, estadoCivil);
    }

    public Estudiante(int legajoEst, Carrera carrera, int dni, String nombre, String apellido, String email, String telefono, LocalDate fechaNacimiento, Genero genero, EstadoCivil estadoCivil) {
        validarLegajo(legajoEst);
        validarDni(dni);
        validarTexto(nombre, "nombre");
        validarTexto(apellido, "apellido");
        validarEmail(email);
        validarTelefono(telefono);
        validarFechaNacimiento(fechaNacimiento);
        this(legajoEst, carrera, 0.0, 0, dni, nombre, apellido, email, telefono, fechaNacimiento, genero, estadoCivil);
    }

    public int getLegajoEst() {
        return legajoEst;
    }

    public Carrera getCarrera() {
        return carrera;
    }

    public double getPromedio() {
        return promedio;
    }

    public int getCantMateriasAprobadas() {
        return cantMateriasAprobadas;
    }
    
    public static void validarLegajo(int legajo) { 
        if (legajo <= 0) { 
            throw new IllegalArgumentException("El legajo del estudiante debe ser un número entero positivo."); 
        } 
    }
    
    public static void validarPromedio(double promedio) { 
        if (promedio < 0.0 || promedio > 10.0) { 
            throw new IllegalArgumentException("El promedio debe estar entre 0.0 y 10.0."); 
        } 
    }
    
    public static void validarMaterias(int materias) { 
        if (materias < 0) { 
            throw new IllegalArgumentException("La cantidad de materias aprobadas no puede ser negativa."); 
        } 
    }

    public void setLegajoEst(int legajoEst) {
        validarLegajo(legajoEst);
        this.legajoEst = legajoEst;
    }

    public void setCarrera(Carrera carrera) {
        if (carrera == null) throw new IllegalArgumentException("La carrera no puede ser nula.");
        this.carrera = carrera;
    }

    public void setPromedio(double promedio) {
        validarPromedio(promedio);
        this.promedio = promedio;
    }

    public void setCantMateriasAprobadas(int cantMateriasAprobadas) {
        validarMaterias(cantMateriasAprobadas);
        this.cantMateriasAprobadas = cantMateriasAprobadas;
    }

    @Override
    public String toString() {
        return super.toString() + " Estudiante{" + "legajoEst=" + legajoEst + ", carrera=" + carrera.getNombre() + ", promedio=" + promedio + ", cantMateriasAprobadas=" + cantMateriasAprobadas + '}';
    }
    
    @Override public String getRol() { 
        return "Estudiante"; 
    }
    
    @Override
    public String toCSV() {
        Universidad universidad = carrera.getUniversidad();
        return String.join(";",
            super.toCSV(),
            String.valueOf(legajoEst),
            String.valueOf(carrera.getIdCarrera()),
            limpiar(carrera.getNombre()),
            String.valueOf(universidad.getIdUniversidad()),
            limpiar(universidad.getNombreCompleto()),
            limpiar(universidad.getSigla()),
            String.valueOf(promedio),
            String.valueOf(cantMateriasAprobadas));
}
}
