package guia2.ejercicio1;

public class EmpleadoTiempoCompleto extends Empleado {

    public EmpleadoTiempoCompleto(String nombre, double salarioMensual){
        super(nombre, salarioMensual);
    }

    @Override
    public double calcularPago(){
        return getSalario();
    }

}
