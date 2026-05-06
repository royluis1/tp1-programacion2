/**
 * Clase SistemaGestor
 * Su propósito es administrar la configuración principal de la aplicación,
 * gestionar las conexiones y demostrar el uso de comentarios y variables estáticas.
 */
public class SistemaGestor {

    /*
     * Bloque de configuración inicial:
     * Aquí se definen los parámetros globales que utilizará el sistema 
     * para conectarse a las bases de datos y otros servicios externos.
     */
    
    // Ejercicio 1.2: Constante con modificadores static y final
    public static final int MAX_CONEXIONES = 10;

    public void mostrarConfiguracion() {
        // Variable local que almacena el estado actual del sistema
        boolean estadoActivo = true; 
        
        System.out.println("Estado del sistema: " + (estadoActivo ? "Activo" : "Inactivo"));
        
        /* 
         * ¿Por qué MAX_CONEXIONES es static y final?
         * - static: Significa que la variable pertenece a la clase SistemaGestor y no a sus instancias. 
         *   No hace falta crear un objeto para acceder a ella, y todas las instancias comparten este mismo valor.
         * - final: Indica que es una constante. Una vez asignado el valor 10, no puede ser reasignado 
         *   ni modificado en ninguna otra parte del programa.
         */
        System.out.println("El número máximo de conexiones permitidas es: " + MAX_CONEXIONES);
    }
}