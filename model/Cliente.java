package model;

import java.time.LocalDate;

public class Cliente extends Persona implements Bonificable {
    
    private int idCliente; 
    private CategoriaCliente categoriaCliente; 
    private double limiteCredito; 
    private LocalDate fechaUltimaCompra; 
    private EstadoCuenta estadoCuenta;

    public Cliente(int idCliente, CategoriaCliente categoriaCliente, double limiteCredito, LocalDate fechaUltimaCompra, EstadoCuenta estadoCuenta, int dni, String nombre, String apellido, String email, String telefono, LocalDate fechaNacimiento, Genero genero, EstadoCivil estadoCivil) {
        validarIdCliente(idCliente);
        validarLimiteCredito(limiteCredito);
        validarFechaCompra(fechaUltimaCompra);
        if (categoriaCliente == null) throw new IllegalArgumentException("La categoría no puede ser nula.");
        if (estadoCuenta == null) throw new IllegalArgumentException("El estado de cuenta no puede ser nulo.");
        super(dni, nombre, apellido, email, telefono, fechaNacimiento, genero, estadoCivil);
        this.idCliente = idCliente;
        this.categoriaCliente = categoriaCliente;
        this.limiteCredito = limiteCredito;
        this.fechaUltimaCompra = fechaUltimaCompra;
        this.estadoCuenta = estadoCuenta;
}

public Cliente(int idCliente, CategoriaCliente categoriaCliente, double limiteCredito, EstadoCuenta estadoCuenta, int dni, String nombre, String apellido, String email, String telefono, LocalDate fechaNacimiento, Genero genero, EstadoCivil estadoCivil) {
    validarIdCliente(idCliente);
    validarLimiteCredito(limiteCredito);
    validarDni(dni);
    validarTexto(nombre, "nombre");
    validarTexto(apellido, "apellido");
    validarEmail(email);
    validarTelefono(telefono);
    validarFechaNacimiento(fechaNacimiento);
    this(idCliente, categoriaCliente, limiteCredito, LocalDate.now(), estadoCuenta, dni, nombre, apellido, email, telefono, fechaNacimiento, genero, estadoCivil);
}

public Cliente(int idCliente, double limiteCredito, int dni, String nombre, String apellido, String email, String telefono, LocalDate fechaNacimiento, Genero genero) {
    validarIdCliente(idCliente);
    validarLimiteCredito(limiteCredito);
    validarDni(dni);
    validarTexto(nombre, "nombre");
    validarTexto(apellido, "apellido");
    validarEmail(email);
    validarTelefono(telefono);
    validarFechaNacimiento(fechaNacimiento);
    this(idCliente, CategoriaCliente.NUEVO, limiteCredito, LocalDate.now(), EstadoCuenta.AL_DIA, dni, nombre, apellido, email, telefono, fechaNacimiento, genero, EstadoCivil.SOLTERO);
}

    public int getIdCliente() {
        return idCliente;
    }

    public CategoriaCliente getCategoriaCliente() {
        return categoriaCliente;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    public LocalDate getFechaUltimaCompra() {
        return fechaUltimaCompra;
    }

    public EstadoCuenta getEstadoCuenta() {
        return estadoCuenta;
    }
    
    public static void validarIdCliente(int id) { 
        if (id <= 0) { 
            throw new IllegalArgumentException("El ID de cliente debe ser un número entero positivo."); 
        } 
    }
    
    public static void validarLimiteCredito(double limite) { 
        if (limite < 0) { 
            throw new IllegalArgumentException("El límite de crédito no puede ser negativo."); 
        } 
    }
    
    public static void validarFechaCompra(LocalDate fecha) { 
        if (fecha == null || fecha.isAfter(LocalDate.now())) { 
            throw new IllegalArgumentException("La fecha de última compra no puede ser nula ni futura."); 
        } 
    }

    public void setIdCliente(int idCliente) {
        validarIdCliente(idCliente);
        this.idCliente = idCliente;
    }

    public void setCategoriaCliente(CategoriaCliente categoriaCliente) {
        if (categoriaCliente == null) throw new IllegalArgumentException("La categoría no puede ser nula.");
        this.categoriaCliente = categoriaCliente;
    }

    public void setLimiteCredito(double limiteCredito) {
        validarLimiteCredito(limiteCredito);
        this.limiteCredito = limiteCredito;
    }

    public void setFechaUltimaCompra(LocalDate fechaUltimaCompra) {
        validarFechaCompra(fechaUltimaCompra);
        this.fechaUltimaCompra = fechaUltimaCompra;
    }

    public void setEstadoCuenta(EstadoCuenta estadoCuenta) {
        if (estadoCuenta == null) throw new IllegalArgumentException("El estado de cuenta no puede ser nulo.");
        this.estadoCuenta = estadoCuenta;
    }

    @Override
    public String toString() {
        return super.toString() + " Cliente{" + "idCliente=" + idCliente + ", categoriaCliente=" + categoriaCliente + ", limiteCredito=" + limiteCredito + ", fechaUltimaCompra=" + fechaUltimaCompra + ", estadoCuenta=" + estadoCuenta + '}';
    }
    
    @Override 
    public String getRol() { 
        return "Cliente"; 
    }
    
    @Override
    public String toCSV() {
        return String.join(";",
                super.toCSV(),
                String.valueOf(idCliente),
                categoriaCliente.name(),
                String.valueOf(limiteCredito),
                fechaUltimaCompra.toString(),
                estadoCuenta.name());
    }
    
    @Override
    public double calcularBono() {
        double bonificacion = this.limiteCredito * 0.05;
        if (this.categoriaCliente == CategoriaCliente.VIP || this.categoriaCliente == CategoriaCliente.ULTRAVIP) {
            bonificacion = this.limiteCredito * 0.10;
        }
        return bonificacion;
    }
}
