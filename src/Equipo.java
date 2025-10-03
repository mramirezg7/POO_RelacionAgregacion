public class Equipo {
    private String nombreProyecto;

    //Agregacion
    private Empleado jefe;
    private Empleado empleado1;
    private Empleado empleado2;

    public Equipo (String nombreProyecto){
        this.nombreProyecto = nombreProyecto;
    }

    public void asignarJefe (Empleado empleado){
        this.jefe = empleado;
        System.out.println(empleado.getNombre() +
                " es ahora el jefe del proyecto" + nombreProyecto + ".");
    }

    public void asignarEmpleado1 (Empleado empleado){
        this.empleado1 = empleado;
        System.out.println(empleado.getNombre() +
                " es ahora parte del equipo como Empleado 1.");
    }

    public void mostrarEstadoEquipo (){
        System.out.println("\n--- Estado del Equipo: " +
                nombreProyecto + " ---");

        if (jefe != null){
            System.out.println("Jefe: ");
            jefe.trabajar();
        }

        if (empleado1 != null){
            System.out.println("Empleado 1: ");
            empleado1.trabajar();
        }

        if (empleado2 != null){
            System.out.println("Empleado 2: ");
            empleado2.trabajar();
        }
        else {
            System.out.println("(El puesto de Empleado 2 está vacante)");
        }

    }



}
