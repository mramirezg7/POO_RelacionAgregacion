public class Empleado {
    private String nombre;
    private String cargo;

    public Empleado (String objetoNombre, String objetoCargo){
        this.nombre = objetoNombre;
        this.cargo = objetoCargo;
    }

    public String getNombre(){
        return nombre;
    }
    public String getCargo(){
        return cargo;
    }

    public void trabajar(){
        System.out.println(nombre + " está ejerciendo sus funcionaes de " + cargo + ".");
    }

}
