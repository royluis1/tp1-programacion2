public class Main {
    public static void main(String[] args) {
        System.out.println("=== PRUEBAS SECCIÓN 1 ===");
        
        // Prueba SistemaGestor
        SistemaGestor gestor = new SistemaGestor();
        gestor.mostrarConfiguracion();
        
        System.out.println("\n--- Prueba CuentaBancaria ---");
        CuentaBancaria cuenta = new CuentaBancaria("AR123456789", 1000.0);
        System.out.println("Saldo inicial: $" + cuenta.getSaldo());
        cuenta.depositar(500); // Depósito válido
        cuenta.depositar(-200); // Intento de depósito inválido (se bloquea por encapsulación)
        
        System.out.println("\n=== PRUEBAS SECCIÓN 2 ===");
        
        // Prueba Reporte
        Reporte reporte = new Reporte();
        reporte.generarEncabezado();
        System.out.println(reporte.obtenerCuerpo());
        
        System.out.println("\n--- Prueba var-args en Reporte ---");
        // Llamada pasándole tres cadenas
        reporte.imprimirSecciones("Introducción", "Desarrollo", "Conclusión");
        // Llamada sin pasarle ningún argumento
        reporte.imprimirSecciones();

        System.out.println("\n--- Prueba Usuario (Sobrecarga) ---");
        // Probando sobrecarga de constructores
        Usuario user1 = new Usuario();
        Usuario user2 = new Usuario("Lucas");
        Usuario user3 = new Usuario("Marcos", 25);
        
        user1.mostrarInfo();
        user2.mostrarInfo();
        user3.mostrarInfo();
        
        // Probando sobrecarga de métodos
        user3.actualizarPerfil("marcos@mail.com");
        user3.actualizarPerfil("marcos.nuevo@mail.com", 265712345);
    }
}