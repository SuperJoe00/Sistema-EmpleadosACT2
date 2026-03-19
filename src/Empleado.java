/**
 * Clase base Empleado que define los atributos y métodos básicos
 * de un trabajador en la empresa.
 */
public class Empleado {
    // 1. Definición de atributos (Propiedades del objeto)
    // Se usa 'protected' para que las clases derivadas puedan acceder a ellos en el futuro.
    protected String nombre;
    protected int id;
    protected double salarioBase;

    // 2. Implementación de Constructor
    // Método especial para inicializar los objetos al momento de crearlos.
    public Empleado(String nombre, int id, double salarioBase) {
        this.nombre = nombre;
        this.id = id;
        this.salarioBase = salarioBase;
    }

    // 3. Implementación de métodos
    // Método para calcular el salario del empleado.
    public double calcularSalario() {
        return this.salarioBase;
    }

    // Método para mostrar la información básica en consola.
    public void mostrarInformacion() {
        System.out.println("--- Información del Empleado ---");
        System.out.println("ID: " + this.id);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Salario Base: $" + this.salarioBase);
    }
}