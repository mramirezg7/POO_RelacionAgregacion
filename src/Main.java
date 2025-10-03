//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Empleado maria = new Empleado("María Lopez", "Desarrolladora Senior");
        Empleado carlos = new Empleado("Carlos Ruiz", "Diseñador UX");

        Equipo proyectoDigital = new Equipo("Campaña Digital 2025");

        proyectoDigital.asignarJefe(maria);
        proyectoDigital.asignarEmpleado1(carlos);

        proyectoDigital.mostrarEstadoEquipo();

        maria.trabajar(); // María sigue existiendo de forma independiente.

    }
}