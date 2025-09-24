package guia2.ejercicio1;

public class EmpleadoPorHoras extends Empleado {

    private double horasTrabajadas;
    private double valorHora;

    public EmpleadoPorHoras(String nombre, double valorHora, double horasTrabajadas){
        super(nombre, 0.0);
        this.valorHora = valorHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getHorasTrabajadas(){
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(double horasTrabajadas){
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getValorHora(){
        return valorHora;
    }

    public void setValorHora(double valorHora){
        this.valorHora = valorHora;
    }

    @Override
    public double calcularPago(){
        return horasTrabajadas * valorHora;
    }

    @Override
    public String toString() {
        return String.format("%s (PorHoras) - ValorHora=%.2f, horas=%.2f -> pago=%.2f",
                getNombre(), valorHora, horasTrabajadas, calcularPago());
    }

}
