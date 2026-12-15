package persistence;

import java.util.List;

public interface CRUD<T> {
    
    void agregar(T elemento); 
    List<T> obtenerTodos(); 
    boolean actualizar(T elementoViejo, T elementoNuevo); 
    boolean eliminar(T elemento); 
    
}
 