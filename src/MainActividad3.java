/**
 * Clase principal para probar la herencia y el polimorfismo.
 */
public class MainActividad3 {
    public static void main(String[] args) {
        System.out.println("--- SISTEMA DE RECURSOS HUMANOS (V2 con Herencia) ---\n");

        // Instanciación de las clases derivadas
        Gerente gerenteVentas = new Gerente("Laura Gómez", 2001, 20000.00, 5000.00);
        Desarrollador devBackend = new Desarrollador("Carlos Ruiz", 3001, 18000.00, "Java");

        // Prueba de métodos heredados y sobreescritos
        System.out.println(">> Perfil de Gerencia:");
        gerenteVentas.mostrarInformacion();
        System.out.println("Salario Total a pagar: $" + gerenteVentas.calcularSalario() + "\n");

        System.out.println(">> Perfil de Desarrollo:");
        devBackend.mostrarInformacion();
        System.out.println("Salario Total a pagar: $" + devBackend.calcularSalario() + "\n");
    }
}