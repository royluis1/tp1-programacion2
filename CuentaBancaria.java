public class CuentaBancaria {
    
    // Encapsulación: Campos privados para evitar modificación directa desde el exterior
    private String numeroCuenta;
    private double saldo;

    // Constructor
    public CuentaBancaria(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        // Reutilizamos la lógica de validación del depósito
        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = 0;
            System.out.println("El saldo inicial no puede ser negativo. Se inicializó en 0.");
        }
    }
// Método público para obtener el número de cuenta (Getter)
    public String getNumeroCuenta() {
        return this.numeroCuenta;
    }

    // Método público para obtener el saldo actual de la cuenta
    public double getSaldo() {
        return this.saldo;
    }

    // Método público con validación interna
    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito exitoso. Nuevo saldo: $" + this.saldo);
        } else {
            System.out.println("Error: No se pueden depositar montos negativos o iguales a cero.");
        }
    }
} 

