package guia2.ejercicio1;

public abstract class Empleado {
    private String nombre;
    private double salario;

    public Empleado(String nombre, double salario){
        this.nombre = nombre;
        this.salario = salario;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public double getSalario(){
        return salario;
    }

    public void setSalario(double salario){
        this.salario = salario;
    }

    public abstract double calcularPago();

    @Override
    public String toString(){
        return String.format("%s (%s) -> pago=%2.f", nombre , this.getClass().getSimpleName(), calcularPago());
    }


}
