package persistence;

import exception.ElementoDuplicadoException;
import exception.ElementoNoEncontradoException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class GestorGenerico<T extends CSVSerializable> implements CRUD<T>, Iterable<T>, Persistible<T> {

    private final List<T> elementos = new ArrayList<>();

    @Override
    public void agregar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("El elemento a agregar no puede ser nulo.");
        }
        if (elementos.contains(elemento)) {
            throw new ElementoDuplicadoException("El elemento " + elemento + " ya se encuentra en el sistema.");
        }
        elementos.add(elemento);
    }

    @Override
    public List<T> obtenerTodos() {
        return new ArrayList<>(elementos);
    }

    @Override
    public boolean actualizar(T elementoViejo, T elementoNuevo) {
        int indice = elementos.indexOf(elementoViejo);
        if (indice == -1 || elementoNuevo == null) {
            return false;
        }
        int otro = elementos.indexOf(elementoNuevo);
        if (otro != -1 && otro != indice) {
            throw new ElementoDuplicadoException("El elemento " + elementoNuevo + " ya se encuentra en el sistema.");
        }
        elementos.set(indice, elementoNuevo);
        return true;
    }

    @Override
    public boolean eliminar(T elemento) {
        return elementos.remove(elemento);
    }

    // Iterator personalizado
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int posicion = 0;
            private boolean puedeEliminar = false;

            @Override
            public boolean hasNext() {
                return posicion < elementos.size();
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException("No hay más elementos.");
                }
                puedeEliminar = true;
                return elementos.get(posicion++);
            }

            @Override
            public void remove() {
                if (!puedeEliminar) {
                    throw new IllegalStateException("Primero hay que llamar a next().");
                }
                elementos.remove(--posicion);
                puedeEliminar = false;
            }
        };
    }

    public List<T> ordenar() {
        List<T> copia = obtenerTodos();
        copia.sort(null);
        return copia;
    }

    public List<T> ordenar(Comparator<? super T> criterio) {
        List<T> copia = obtenerTodos();
        copia.sort(criterio);
        return copia;
    }

    public List<T> filtrar(Predicate<? super T> condicion) {
        List<T> resultado = new ArrayList<>();
        copiarSi(condicion, resultado);
        return resultado;
    }

    public void copiarSi(Predicate<? super T> condicion, Collection<? super T> destino) {
        for (T elemento : this) {
            if (condicion.test(elemento)) {
                destino.add(elemento);
            }
        }
    }
    
    public T buscarOExcepcion(Predicate<? super T> condicion) { 
        T encontrado = buscar(condicion); 
        if (encontrado == null) { 
            throw new ElementoNoEncontradoException("No se encontró ningún elemento que cumpla con el criterio especificado."); 
    } 
    return encontrado; }

    public void aplicar(Consumer<? super T> accion) {
        for (T elemento : this) {
            accion.accept(elemento);
        }
    }

    public <R> List<R> transformar(Function<? super T, ? extends R> funcion) {
        List<R> resultado = new ArrayList<>();
        for (T elemento : this) {
            resultado.add(funcion.apply(elemento));
        }
        return resultado;
    }

    private T buscar(Predicate<? super T> condicion) {
        for (T elemento : this) {
            if (condicion.test(elemento)) {
                return elemento;
            }
    }
    return null;
    }
    
    @Override 
    public void guardarBinario(String ruta) throws IOException { 
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ruta))) { 
        oos.writeObject(elementos); 
        } 
    }
    
    @Override
    public void cargarBinario(String ruta) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ruta))) {
            List<T> leidos = (List<T>) ois.readObject();
            elementos.clear();
            elementos.addAll(leidos);
        }
    }
    
    @Override
    public void guardarCSV(String ruta, String encabezado) throws IOException { 
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ruta))) { 
            writer.write(encabezado); 
            writer.newLine(); 
            for (T e : elementos) { 
                writer.write(e.toCSV());
                writer.newLine(); 
            } 
        }
    }
    
    @Override
    public void cargarCSV(String ruta, Function<String, ? extends T> conversor) throws IOException {
    List<T> leidos = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(ruta))) {
            String linea = reader.readLine();
            while ((linea = reader.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    leidos.add(conversor.apply(linea));
                }
            }
        }

        elementos.clear();
        for (T elemento : leidos) {
            agregar(elemento);
        }
    }
    
    @Override
    public void exportarReporte(String ruta, String titulo, Predicate<? super T> criterio, Function<? super T, String> formateador) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ruta))) {
            writer.write(titulo);
            writer.newLine();
            writer.write("----------------------------------------------------------");
            writer.newLine();
            for (T e : elementos) {
                if (criterio.test(e)) {
                    writer.write(formateador.apply(e));
                    writer.newLine();
                }
            }
        }
    }
    
    @Override
    public void guardarJSON(String ruta) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ruta))) {
            writer.write("[");
            writer.newLine();
            for (int i = 0; i < elementos.size(); i++) {
                String datos = elementos.get(i).toCSV().replace(";", "\", \"");
                writer.write("[\"" + datos + "\"]");
                if (i < elementos.size() - 1) {
                    writer.write(",");
                }
                writer.newLine();
            }
            writer.write("]");
        }
    }

    @Override
    public void cargarJSON(String ruta, Function<String, ? extends T> conversor) throws IOException {
        List<T> leidos = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (linea.startsWith("[\"")) {
                    int fin = linea.lastIndexOf("\"]");
                    String csv = linea.substring(2, fin).replace("\", \"", ";");
                    leidos.add(conversor.apply(csv));
                }
            }
        }

    elementos.clear();
    for (T elemento : leidos) {
        agregar(elemento);
    }
}
}