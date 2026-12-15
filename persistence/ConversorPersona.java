package persistence;

import java.time.LocalDate;
import model.*;

public class ConversorPersona {

    public static Persona desdeCSV(String linea) {
        String[] datos = linea.split(";");

        String tipo = datos[0];
        int dni = Integer.parseInt(datos[1]);
        String nombre = datos[2];
        String apellido = datos[3];
        String email = datos[4];
        String telefono = datos[5];
        LocalDate fecha = LocalDate.parse(datos[6]);
        Genero genero = Genero.valueOf(datos[7]);
        EstadoCivil estado = EstadoCivil.valueOf(datos[8]);

        if (tipo.equals("Cliente")) {
            return new Cliente(Integer.parseInt(datos[9]), CategoriaCliente.valueOf(datos[10]), Double.parseDouble(datos[11]), LocalDate.parse(datos[12]), EstadoCuenta.valueOf(datos[13]), dni, nombre, apellido, email, telefono, fecha, genero, estado);
        }

        if (tipo.equals("Empleado")) {
            return new Empleado(Integer.parseInt(datos[9]), Double.parseDouble(datos[10]), Sector.valueOf(datos[11]), datos[12], dni, nombre, apellido, email, telefono, fecha, genero, estado);
        }

        if (tipo.equals("Estudiante")) {
            Universidad universidad = new Universidad(Integer.parseInt(datos[12]), datos[13], datos[14]);
            Carrera carrera = new Carrera(Integer.parseInt(datos[10]), datos[11], universidad);
            return new Estudiante(Integer.parseInt(datos[9]), carrera, Double.parseDouble(datos[15]), Integer.parseInt(datos[16]), dni, nombre, apellido, email, telefono, fecha, genero, estado);
        }

        throw new IllegalArgumentException("Tipo de persona desconocido: " + tipo);
    }
}
