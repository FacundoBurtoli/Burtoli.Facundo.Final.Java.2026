package app;

import exception.ElementoDuplicadoException;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import javafx.application.Application;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import model.*;
import persistence.*;

public class Main extends Application{

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        GestorGenerico<Persona> gestor = new GestorGenerico<>();

        Universidad universidad = new Universidad(1, "Universidad Tecnologica Nacional", "UTN");
        Carrera carrera = new Carrera(1, "Programacion", universidad);

        Empleado empleado = new Empleado(1, 1000000, Sector.SISTEMAS, 30111222, "Ana", "Gomez",
                "ana@mail.com", "1122334455", LocalDate.of(1990, 5, 10), Genero.FEMENINO);
        Cliente cliente = new Cliente(1, 50000, 35222333, "Marta", "Alvarez",
                "marta@mail.com", "1144556677", LocalDate.of(1995, 8, 20), Genero.FEMENINO);
        Estudiante estudiante = new Estudiante(100, carrera, 8.5, 40111222, "Luis", "Perez",
                "luis@mail.com", "1133445566", LocalDate.of(2001, 3, 2), Genero.MASCULINO, EstadoCivil.SOLTERO);

        gestor.agregar(empleado);
        gestor.agregar(cliente);
        gestor.agregar(estudiante);

        try {
            gestor.agregar(empleado);
        } catch (ElementoDuplicadoException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("--- Por DNI ---");
        for (Persona p : gestor.ordenar()) {
            System.out.println(p);
        }

        System.out.println("--- Por apellido ---");
        for (Persona p : gestor.ordenar(new ComparadorPorApellido())) {
            System.out.println(p);
        }

        System.out.println("--- Por edad ---");
        for (Persona p : gestor.ordenar(new ComparadorPorEdad())) {
            System.out.println(p);
        }

        gestor.aplicar(p -> {
            if (p instanceof Empleado) {
                Empleado e = (Empleado) p;
                e.setSueldo(e.getSueldo() * 1.10);
            }
        });

        List<String> nombres = gestor.transformar(p -> p.getNombre());
        System.out.println(nombres);

        gestor.guardarBinario("personas.dat");
        gestor.cargarBinario("personas.dat");

        gestor.guardarCSV("personas.csv", "tipo;dni;nombre;apellido;email;telefono;nacimiento;genero;estadoCivil;datos propios");
        gestor.cargarCSV("personas.csv", linea -> ConversorPersona.desdeCSV(linea));

        gestor.guardarJSON("personas.json");
        gestor.cargarJSON("personas.json", linea -> ConversorPersona.desdeCSV(linea));

        gestor.exportarReporte("reporte.txt", "Mayores de 30", p -> p.getEdad() > 30, p -> p.toString());

        System.out.println("--- Cargados desde JSON ---");
        for (Persona p : gestor) {
            System.out.println(p);
        }
    }

    @Override
    public void start(Stage stage) throws Exception {
        
        Label lbl = new Label("g");
        
    }
}
