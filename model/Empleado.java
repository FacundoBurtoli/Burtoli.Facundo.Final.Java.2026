
package model;

import java.time.LocalDate;

public class Empleado extends Persona implements Bonificable {
    
    private int legajoEmp; 
    private double sueldo; 
    private Sector sector; 
    private String contactoEmergencia;

    public Empleado(int legajoEmp, double sueldo, Sector sector, String contactoEmergencia, int dni, String nombre, String apellido, String email, String telefono, LocalDate fechaNacimiento, Genero genero, EstadoCivil estadoCivil) {
        validarLegajo(legajoEmp);
        validarSueldo(sueldo);
        validarTelefono(contactoEmergencia);
        if (sector == null) throw new IllegalArgumentException("El sector no puede ser nulo.");
        super(dni, nombre, apellido, email, telefono, fechaNacimiento, genero, estadoCivil);
        this.legajoEmp = legajoEmp;
        this.sueldo = sueldo;
        this.sector = sector;
        this.contactoEmergencia = contactoEmergencia;
    }

    public Empleado(int legajoEmp, double sueldo, Sector sector, int dni, String nombre, String apellido, String email, String telefono, LocalDate fechaNacimiento, Genero genero, EstadoCivil estadoCivil) {
        validarLegajo(legajoEmp);
        validarSueldo(sueldo);
        validarDni(dni);
        validarTexto(nombre, "nombre");
        validarTexto(apellido, "apellido");
        validarEmail(email);
        validarTelefono(telefono);
        validarFechaNacimiento(fechaNacimiento);
        this(legajoEmp, sueldo, sector, "1100000000", dni, nombre, apellido, email, telefono, fechaNacimiento, genero, estadoCivil);
    }

    public Empleado(int legajoEmp, double sueldo, Sector sector, int dni, String nombre, String apellido, String email, String telefono, LocalDate fechaNacimiento, Genero genero) {
        validarLegajo(legajoEmp);
        validarSueldo(sueldo);
        validarDni(dni);
        validarTexto(nombre, "nombre");
        validarTexto(apellido, "apellido");
        validarEmail(email);
        validarTelefono(telefono);
        validarFechaNacimiento(fechaNacimiento);
        this(legajoEmp, sueldo, sector, "1100000000", dni, nombre, apellido, email, telefono, fechaNacimiento, genero, EstadoCivil.SOLTERO);
    }
    
    public int getLegajoEmp() {
        return legajoEmp;
    }

    public double getSueldo() {
        return sueldo;
    }

    public Sector getSector() {
        return sector;
    }

    public String getContactoEmergencia() {
        return contactoEmergencia;
    }
    
    public static void validarLegajo(int legajo) { 
        if (legajo <= 0) { 
            throw new IllegalArgumentException("El legajo del empleado debe ser un número entero positivo."); 
        } 
    }
    
    public static void validarSueldo(double sueldo) { 
        if (sueldo < 0) { 
            throw new IllegalArgumentException("El sueldo no puede ser negativo."); 
        } 
    }

    public void setLegajoEmp(int legajoEmp) {
        validarLegajo(legajoEmp);
        this.legajoEmp = legajoEmp;
    }

    public void setSueldo(double sueldo) {
        validarSueldo(sueldo);
        this.sueldo = sueldo;
    }

    public void setSector(Sector sector) {
        if (sector == null) throw new IllegalArgumentException("El sector no puede ser nulo.");
        this.sector = sector;
    }

    public void setContactoEmergencia(String contactoEmergencia) {
        validarTelefono(contactoEmergencia);
        this.contactoEmergencia = contactoEmergencia;
    }

    @Override
    public String toString() {
        return super.toString() + " Empleado{" + "legajoEmp=" + legajoEmp + ", sueldo=" + sueldo + ", sector=" + sector + ", contactoEmergencia=" + contactoEmergencia + '}';
    }
    
    @Override
    public String getRol(){
        return "Empleado";
    }
    
    @Override public double calcularBono() { 
        double bonificacion = this.sueldo * 0.10;
        if (this.sector == Sector.SISTEMAS || this.sector == Sector.VENTAS) { 
            bonificacion = this.sueldo * 0.15; 
        } 
        return bonificacion;
    }

    @Override
    public String toCSV() {
        return String.join(";",
                super.toCSV(),
                String.valueOf(legajoEmp),
                String.valueOf(sueldo),
                sector.name(),
                limpiar(contactoEmergencia));
    }
    
    
    
}
