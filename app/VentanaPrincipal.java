package app;

import exception.ElementoDuplicadoException;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.*;
import persistence.*;

public class VentanaPrincipal extends Application {

    private GestorGenerico<Persona> gestor = new GestorGenerico<>();
    private ListView<Persona> lista = new ListView<>();

    private ComboBox<String> comboOrden = new ComboBox<>();
    private ComboBox<String> comboFiltro = new ComboBox<>();
    private ComboBox<String> comboFormato = new ComboBox<>();

    private ComboBox<String> comboTipo = new ComboBox<>();
    private TextField txtDni = new TextField();
    private TextField txtNombre = new TextField();
    private TextField txtApellido = new TextField();
    private TextField txtEmail = new TextField();
    private TextField txtTelefono = new TextField();
    private DatePicker fechaNacimiento = new DatePicker();
    private ComboBox<Genero> comboGenero = new ComboBox<>();
    private TextField txtDato = new TextField();
    private TextField txtContacto = new TextField();

    @Override
    public void start(Stage stage) {
        cargarDatosDePrueba();

        comboOrden.getItems().addAll("DNI", "Apellido", "Edad");
        comboOrden.setValue("DNI");
        comboFiltro.getItems().addAll("Todos", "Empleado", "Cliente", "Estudiante");
        comboFiltro.setValue("Todos");
        comboFormato.getItems().addAll("Binario", "CSV", "JSON");
        comboFormato.setValue("Binario");
        mostrar();

        comboTipo.getItems().addAll("Empleado", "Cliente", "Estudiante");
        comboTipo.setValue("Empleado");
        comboGenero.getItems().addAll(Genero.values());

        comboGenero.setPromptText("Género");
        txtDni.setPromptText("DNI");
        txtNombre.setPromptText("Nombre");
        txtApellido.setPromptText("Apellido");
        txtEmail.setPromptText("Email");
        txtTelefono.setPromptText("Teléfono");
        fechaNacimiento.setPromptText("Nacimiento");
        txtDato.setPromptText("Sueldo");
        txtContacto.setPromptText("Contacto de emergencia");

        comboOrden.setOnAction(evento -> mostrar());
        comboFiltro.setOnAction(evento -> mostrar());
        comboTipo.setOnAction(evento -> cambiarTipo());
        lista.setOnMouseClicked(evento -> completarFormulario());

        Button botonAgregar = new Button("Agregar");
        botonAgregar.setOnAction(evento -> agregarPersona());

        Button botonActualizar = new Button("Actualizar");
        botonActualizar.setOnAction(evento -> actualizarSeleccionado());

        Button botonEliminar = new Button("Eliminar");
        botonEliminar.setOnAction(evento -> eliminarSeleccionado());

        Button botonAumentar = new Button("Aumentar sueldos 10%");
        botonAumentar.setOnAction(evento -> aumentarSueldos());

        Button botonGuardar = new Button("Guardar");
        botonGuardar.setOnAction(evento -> guardar());

        Button botonCargar = new Button("Cargar");
        botonCargar.setOnAction(evento -> cargar());

        Button botonExportar = new Button("Exportar TXT");
        botonExportar.setOnAction(evento -> exportar());

        HBox filaVista = new HBox(10, new Label("Ordenar por:"), comboOrden,
                new Label("Mostrar:"), comboFiltro);
        HBox fila1 = new HBox(10, comboTipo, txtDni, txtNombre, txtApellido);
        HBox fila2 = new HBox(10, txtEmail, txtTelefono, fechaNacimiento, comboGenero);
        HBox fila3 = new HBox(10, txtDato, txtContacto);
        HBox filaBotones = new HBox(10, botonAgregar, botonActualizar, botonEliminar, botonAumentar);
        HBox filaArchivos = new HBox(10, new Label("Formato:"), comboFormato,
                botonGuardar, botonCargar, botonExportar);

        VBox contenedor = new VBox(10, filaVista, lista, fila1, fila2, fila3, filaBotones, filaArchivos);
        Scene escena = new Scene(contenedor, 800, 600);

        stage.setTitle("Gestión de Personas");
        stage.setScene(escena);
        stage.show();
    }

    private void cargarDatosDePrueba() {
        Universidad universidad = new Universidad(1, "Universidad Tecnologica Nacional", "UTN");
        Carrera carrera = new Carrera(1, "Programacion", universidad);

        gestor.agregar(new Empleado(1, 1000000, Sector.SISTEMAS, 30111222, "Ana", "Gomez",
                "ana@mail.com", "1122334455", LocalDate.of(1990, 5, 10), Genero.FEMENINO));
        gestor.agregar(new Cliente(2, 50000, 35222333, "Marta", "Alvarez",
                "marta@mail.com", "1144556677", LocalDate.of(1995, 8, 20), Genero.FEMENINO));
        gestor.agregar(new Estudiante(3, carrera, 8.5, 40111222, "Luis", "Perez",
                "luis@mail.com", "1133445566", LocalDate.of(2001, 3, 2), Genero.MASCULINO, EstadoCivil.SOLTERO));
    }

    private void mostrar() {
        String filtro = comboFiltro.getValue();
        List<Persona> personas = gestor.filtrar(p -> filtro.equals("Todos") || p.getRol().equals(filtro));

        if (comboOrden.getValue().equals("Apellido")) {
            personas.sort(new ComparadorPorApellido());
        } else if (comboOrden.getValue().equals("Edad")) {
            personas.sort(new ComparadorPorEdad());
        } else {
            personas.sort(null);
        }

        lista.getItems().setAll(personas);
        lista.refresh();
    }

    private void cambiarTipo() {
        String tipo = comboTipo.getValue();
        txtContacto.setDisable(!tipo.equals("Empleado"));

        if (tipo.equals("Empleado")) {
            txtDato.setPromptText("Sueldo");
        } else if (tipo.equals("Cliente")) {
            txtDato.setPromptText("Límite de crédito");
        } else {
            txtDato.setPromptText("Promedio");
        }
    }

    private Persona crearPersona(int numero) {
        int dni = Integer.parseInt(txtDni.getText());
        double dato = Double.parseDouble(txtDato.getText());
        String tipo = comboTipo.getValue();

        if (tipo.equals("Empleado")) {
            return new Empleado(numero, dato, Sector.SISTEMAS, txtContacto.getText(), dni,
                    txtNombre.getText(), txtApellido.getText(), txtEmail.getText(), txtTelefono.getText(),
                    fechaNacimiento.getValue(), comboGenero.getValue(), EstadoCivil.SOLTERO);
        }
        if (tipo.equals("Cliente")) {
            return new Cliente(numero, dato, dni, txtNombre.getText(),
                    txtApellido.getText(), txtEmail.getText(), txtTelefono.getText(),
                    fechaNacimiento.getValue(), comboGenero.getValue());
        }
        Carrera carrera = new Carrera(1, "Programacion",
                new Universidad(1, "Universidad Tecnologica Nacional", "UTN"));
        return new Estudiante(numero, carrera, dato, dni, txtNombre.getText(),
                txtApellido.getText(), txtEmail.getText(), txtTelefono.getText(),
                fechaNacimiento.getValue(), comboGenero.getValue(), EstadoCivil.SOLTERO);
    }

    private int obtenerNumero(Persona p) {
        if (p instanceof Empleado) {
            return ((Empleado) p).getLegajoEmp();
        }
        if (p instanceof Cliente) {
            return ((Cliente) p).getIdCliente();
        }
        return ((Estudiante) p).getLegajoEst();
    }

    private void agregarPersona() {
        try {
            gestor.agregar(crearPersona(gestor.obtenerTodos().size() + 1));
            mostrar();
        } catch (NumberFormatException e) {
            avisar("El DNI y el dato propio tienen que ser números.");
        } catch (IllegalArgumentException | ElementoDuplicadoException e) {
            avisar(e.getMessage());
        }
    }

    private void actualizarSeleccionado() {
        Persona seleccionada = lista.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            avisar("Primero seleccioná una persona de la lista.");
            return;
        }

        try {
            gestor.actualizar(seleccionada, crearPersona(obtenerNumero(seleccionada)));
            mostrar();
        } catch (NumberFormatException e) {
            avisar("El DNI y el dato propio tienen que ser números.");
        } catch (IllegalArgumentException | ElementoDuplicadoException e) {
            avisar(e.getMessage());
        }
    }

    private void completarFormulario() {
        Persona p = lista.getSelectionModel().getSelectedItem();

        if (p == null) {
            return;
        }

        comboTipo.setValue(p.getRol());
        txtDni.setText(String.valueOf(p.getDni()));
        txtNombre.setText(p.getNombre());
        txtApellido.setText(p.getApellido());
        txtEmail.setText(p.getEmail());
        txtTelefono.setText(p.getTelefono());
        fechaNacimiento.setValue(p.getFechaNacimiento());
        comboGenero.setValue(p.getGenero());
        txtContacto.clear();

        if (p instanceof Empleado) {
            txtDato.setText(String.valueOf(((Empleado) p).getSueldo()));
            txtContacto.setText(((Empleado) p).getContactoEmergencia());
        } else if (p instanceof Cliente) {
            txtDato.setText(String.valueOf(((Cliente) p).getLimiteCredito()));
        } else {
            txtDato.setText(String.valueOf(((Estudiante) p).getPromedio()));
        }
    }

    private void eliminarSeleccionado() {
        Persona seleccionada = lista.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            avisar("Primero seleccioná una persona de la lista.");
            return;
        }

        gestor.eliminar(seleccionada);
        mostrar();
    }

    private void aumentarSueldos() {
        gestor.aplicar(p -> {
            if (p instanceof Empleado) {
                Empleado e = (Empleado) p;
                e.setSueldo(e.getSueldo() * 1.10);
            }
        });
        mostrar();
        avisar("Se aumentó un 10% el sueldo de los empleados.");
    }

    private void guardar() {
        String formato = comboFormato.getValue();

        try {
            if (formato.equals("Binario")) {
                gestor.guardarBinario("personas.dat");
            } else if (formato.equals("CSV")) {
                gestor.guardarCSV("personas.csv",
                        "tipo;dni;nombre;apellido;email;telefono;nacimiento;genero;estadoCivil;datos propios");
            } else {
                gestor.guardarJSON("personas.json");
            }
            avisar("Datos guardados en formato " + formato + ".");
        } catch (IOException e) {
            avisar("No se pudo guardar: " + e.getMessage());
        }
    }

    private void cargar() {
        String formato = comboFormato.getValue();

        try {
            if (formato.equals("Binario")) {
                gestor.cargarBinario("personas.dat");
            } else if (formato.equals("CSV")) {
                gestor.cargarCSV("personas.csv", linea -> ConversorPersona.desdeCSV(linea));
            } else {
                gestor.cargarJSON("personas.json", linea -> ConversorPersona.desdeCSV(linea));
            }
            mostrar();
            avisar("Datos cargados.");
        } catch (IOException | ClassNotFoundException e) {
            avisar("No se pudo cargar: " + e.getMessage());
        }
    }

    private void exportar() {
        String filtro = comboFiltro.getValue();

        try {
            gestor.exportarReporte("reporte.txt", "Listado de personas: " + filtro,
                    p -> filtro.equals("Todos") || p.getRol().equals(filtro),
                    p -> p.toString());
            avisar("Reporte exportado en reporte.txt");
        } catch (IOException e) {
            avisar("No se pudo exportar: " + e.getMessage());
        }
    }

    private void avisar(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION, mensaje);
        alerta.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}