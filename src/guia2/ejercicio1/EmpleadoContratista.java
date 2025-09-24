package guia2.ejercicio1;

public class EmpleadoContratista extends Empleado {

    private double horasTrabajadas;
    private double valorHora;
    private double tarifaProyecto;

    public EmpleadoContratista(String nombre, double valorHora, double horasTrabajadas, double tarifaProyecto){
        super(nombre, 0.0);
        this.valorHora = valorHora;
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaProyecto = tarifaProyecto;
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

    public double getTarifaProyecto(){
        return tarifaProyecto;
    }

    public void setTarifaProyecto(double tarifaProyecto){
        this.tarifaProyecto = tarifaProyecto;
    }

    @Override
    public double calcularPago(){
        return horasTrabajadas + valorHora + tarifaProyecto;
    }

    @Override
    public String toString(){
        return String.format("%s (contratista) - ValorHora=%.2f, Horas=%.2f, tarifaProyecto=%.2f -> Pago=%.2f",
                getNombre(), valorHora, horasTrabajadas, tarifaProyecto, calcularPago());
    }

}
