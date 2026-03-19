/**
 * Clase derivada que hereda de Empleado.
 * Demuestra el uso de herencia y la sobreescritura de métodos.
 */
public class Gerente extends Empleado {
    private double bono; // Atributo exclusivo de Gerente

    // Constructor que usa 'super' para llamar al constructor de la clase base
    public Gerente(String nombre, int id, double salarioBase, double bono) {
        super(nombre, id, salarioBase);
        this.bono = bono;
    }

    // Sobreescritura del método para incluir el bono en el cálculo
    @Override
    public double calcularSalario() {
        return super.calcularSalario() + this.bono;
    }

    // Sobreescritura para mostrar la información extra
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Bono asignado: $" + this.bono);
        System.out.println("Rol: Gerente");
    }
}
