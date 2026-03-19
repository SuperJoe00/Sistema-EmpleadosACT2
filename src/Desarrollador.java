/**
 * Clase derivada que hereda de Empleado.
 */
public class Desarrollador extends Empleado {
    private String lenguajeProgramacion; // Atributo exclusivo

    public Desarrollador(String nombre, int id, double salarioBase, String lenguajeProgramacion) {
        super(nombre, id, salarioBase);
        this.lenguajeProgramacion = lenguajeProgramacion;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Lenguaje principal: " + this.lenguajeProgramacion);
        System.out.println("Rol: Desarrollador");
    }
}
