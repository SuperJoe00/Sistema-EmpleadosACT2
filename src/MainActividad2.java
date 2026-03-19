/**
 * Clase principal para probar la instanciación de objetos y el uso de métodos.
 */
public class MainActividad2 {
    public static void main(String[] args) {
        // 1. Instanciación de objetos a partir de la clase Empleado
        Empleado empleado1 = new Empleado("Juan Pérez", 1001, 15000.00);
        Empleado empleado2 = new Empleado("María López", 1002, 16500.00);

        // 2. Prueba de métodos
        System.out.println("Ejecutando pruebas del sistema de empleados...\n");

        empleado1.mostrarInformacion();
        System.out.println("Salario a pagar: $" + empleado1.calcularSalario() + "\n");

        empleado2.mostrarInformacion();
        System.out.println("Salario a pagar: $" + empleado2.calcularSalario() + "\n");
    }
}