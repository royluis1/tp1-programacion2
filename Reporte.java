public class Reporte {

    // Ejercicio 2.1: Método sin retorno
    public void generarEncabezado() {
        System.out.println("=====================================");
        System.out.println("          REPORTE EMPRESARIAL        ");
        System.out.println("=====================================");
    }

    // Ejercicio 2.1: Método con retorno
    public String obtenerCuerpo() {
        return "Este es el contenido principal del reporte. Aquí se detallan las métricas y resultados.";
    }

    // Ejercicio 2.3: Método con argumentos variables
    public void imprimirSecciones(String... secciones) {
        if (secciones.length == 0) {
            System.out.println("No se proporcionaron secciones para imprimir.");
            return;
        }
        
        System.out.println("Imprimiendo " + secciones.length + " secciones:");
        // Recorriendo los argumentos variables con un bucle
        for (String seccion : secciones) {
            System.out.println("- " + seccion);
        }
    }
}
