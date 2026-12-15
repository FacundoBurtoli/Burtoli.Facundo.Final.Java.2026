package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;
import persistence.CSVSerializable;

public abstract class Persona implements Comparable<Persona>, Serializable, CSVSerializable{
    
    private static final long serialVersionUID = 1L;
    
    private int dni; 
    private String nombre; 
    private String apellido; 
    private String email; 
    private String telefono; 
    private LocalDate fechaNacimiento; 
    private Genero genero; 
    private EstadoCivil estadoCivil;

    public Persona(int dni, String nombre, String apellido, String email, String telefono, LocalDate fechaNacimiento, Genero genero, EstadoCivil estadoCivil) {
        validarDni(dni);
        validarTexto(nombre, "nombre");
        validarTexto(apellido, "apellido");
        validarEmail(email);
        validarTelefono(telefono);
        validarFechaNacimiento(fechaNacimiento);
        if (genero == null) throw new IllegalArgumentException("El género no puede ser nulo.");
        if (estadoCivil == null) throw new IllegalArgumentException("El estado civil no puede ser nulo.");
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
        this.estadoCivil = estadoCivil;
    }
    
    public Persona(int dni, String nombre, String apellido, String email, String telefono, LocalDate fechaNacimiento, Genero genero) { 
        this(dni, nombre, apellido, email, telefono, fechaNacimiento, genero, EstadoCivil.SOLTERO); 
    }
    
    public Persona(int dni, String nombre, String apellido, String email, LocalDate fechaNacimiento, Genero genero) { 
        this(dni, nombre, apellido, email, "1100000000", fechaNacimiento, genero, EstadoCivil.SOLTERO); 
    }
    
    public static void validarDni(int dni) { 
        if (dni <= 0) { 
            throw new IllegalArgumentException("El DNI debe ser un número entero positivo."); 
        } 
    }
    
    public static void validarTexto(String texto, String campo) { 
        if (texto == null || texto.trim().isEmpty()) { 
            throw new IllegalArgumentException("El campo " + campo + " no puede estar vacío."); 
        } 
    }
    
    public static void validarEmail(String email) { 
        if (email == null || !email.contains("@") || !email.contains(".")) { 
            throw new IllegalArgumentException("El formato del email '" + email + "' no es válido."); 
        } 
    }
    
    public static void validarTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) { 
            throw new IllegalArgumentException("El teléfono no puede estar vacío."); 
        }
    }
    
    
    public static void validarFechaNacimiento(LocalDate fecha) { 
        if (fecha == null || fecha.isAfter(LocalDate.now())) { 
            throw new IllegalArgumentException("La fecha de nacimiento no puede ser nula ni futura."); 
        } 
    }

    public int getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public Genero getGenero() {
        return genero;
    }

    public EstadoCivil getEstadoCivil() {
        return estadoCivil;
    }
    
    public int getEdad(){
        if (fechaNacimiento == null) return 0; 
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    public void setDni(int dni) {
        validarDni(dni);
        this.dni = dni;
    }

    public void setNombre(String nombre) {
        validarTexto(nombre, "nombre");
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        validarTexto(apellido, "apellido");
        this.apellido = apellido;
    }

    public void setEmail(String email) {
        validarEmail(email);
        this.email = email;
    }

    public void setTelefono(String telefono) {
        validarTelefono(telefono);
        this.telefono = telefono;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        validarFechaNacimiento(fechaNacimiento);
        this.fechaNacimiento = fechaNacimiento;
    }

    public void setGenero(Genero genero) {
        if (genero == null) throw new IllegalArgumentException("El género no puede ser nulo.");
        this.genero = genero;
    }

    public void setEstadoCivil(EstadoCivil estadoCivil) {
        if (estadoCivil == null) throw new IllegalArgumentException("El estado civil no puede ser nulo.");
        this.estadoCivil = estadoCivil;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dni);
    }

    //Dos Personas son iguales si tienen el mismo dni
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
        final Persona other = (Persona) obj;
        return this.dni == other.dni;
    }

    @Override
    public String toString() {
        return "Persona{" + "dni=" + dni + ", nombre=" + nombre + ", apellido=" + apellido + ", email=" + email + ", telefono=" + telefono + ", fechaNacimiento=" + fechaNacimiento + ", genero=" + genero + ", estadoCivil=" + estadoCivil + '}';
    }
    
    public abstract String getRol();
    
    //Compara por dni
    @Override
    public int compareTo(Persona otra) {
        return Integer.compare(this.dni, otra.dni);
    }
    
    //Saca caracteres que pueden romper el CSV o JSON
    protected static String limpiar(String texto) {
        return texto.replace(";", ",").replace("\n", " ").replace("\"", "'").replace("\\", "/");
    }
    
    @Override
    public String toCSV() {
        return String.join(";",
                getRol(),
                String.valueOf(dni),
                limpiar(nombre),
                limpiar(apellido),
                limpiar(email),
                limpiar(telefono),
                fechaNacimiento.toString(),
                genero.name(),
                estadoCivil.name());
    }
    
    
    
}
