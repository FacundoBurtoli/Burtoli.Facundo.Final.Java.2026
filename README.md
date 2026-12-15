CRUD - GESTION DE PERSONAS

Presentacion:
Hola soy Facundo Burtoli, tengo 22 años y soy estudiante de la Tecnicatura en programacion en la UTN. 

Resumen del programa:
Es una plicación en Java para gestionar personas de tres tipos: empleados, clientes y estudiantes.

Permite:
- Agregar, listar, actualizar y eliminar personas.
- Ordenarlas por DNI, apellido o edad.
- Filtrarlas por tipo.
- Aumentar un 10% el sueldo de todos los empleados.
- Guardar y cargar los datos en formato binario, CSV y JSON.
- Exportar un listado filtrado a un archivo de texto.

Requisitos: 
JDK 25 y JavaFX SDK 27.

Como se usa:
1. Abrir el proyecto en NetBeans.
2. Agregar los `.jar` de la carpeta `lib` de JavaFX en Properties > Libraries.
3. En Properties > Run > VM Options, poner (cambiando la ruta):
   --module-path "C:\ruta\javafx-sdk\lib" --add-modules javafx.controls --enable-native-access=javafx.graphics
4. Ejecutar `VentanaPrincipal.java` (`Shift + F6`).

En la ventana:
- Agregar: elegir el tipo, completar los campos y tocar Agregar.
- Actualizar: hacer clic en una persona, modificar los datos y tocar Actualizar.
- Eliminar: seleccionar una persona y tocar Eliminar.
- Ordenar y filtrar: usar las listas Ordenar por y Mostrar.
- Archivos: elegir el formato y tocar Guardar o Cargar. Exportar TXT genera el reporte.

Demostraciones Graficas:
Pantalla principal:
![Pantalla principal](imagenes/principal.png)

Filtro y orden:
![Filtro](imagenes/filtro.png)
![Orden](imagenes/orden.png)

Exportación del reporte:
![Exportación](imagenes/exportar.png)

Diagrama de clases UML:
![Diagrama UML](imagenes/uml.png)

Archivos de ejemplo:
| [personas.dat](archivos/personas.dat) | Lista serializada en binario | Formato Binario y Guardar |
| [personas.csv](archivos/personas.csv) | Una persona por línea, separada por `;` | Formato CSV y Guardar |
| [personas.json](archivos/personas.json) | Una lista de textos por persona | Formato JSON y Guardar |
| [reporte.txt](archivos/reporte.txt) | Listado filtrado, legible | Exportar TXT |

