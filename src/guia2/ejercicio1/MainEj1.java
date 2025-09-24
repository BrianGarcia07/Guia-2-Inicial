package guia2.ejercicio1;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainEj1 {

    private static final List<Empleado> empleados = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args){
        System.out.println("=== Ejercicio 1 - Gestion de Empleados ===");
        boolean salir = false;
        while(!salir){
            mostrarmenu();
            String opt = sc.nextLine().trim();
            switch(opt){
                case "1": agregarEmpleado(); break;
                case "2": listarEmpleados(); break;
                case "3": mostrarPagosTotales(); break;
                case "4": eliminarEmpleado(); break;
                case "5": salir = true; break;
                default: System.out.println("Opcion invalida. Elige otra opcion...");
            }
        }

        System.out.println("Saliendo....CHAUU!!!");
        sc.close();
    }

    private static void mostrarmenu(){
        System.out.println("\n--- MENU ---");
        System.out.println("1) Agregar empleado");
        System.out.println("2) Listar empleados");
        System.out.println("3) Mostrar pagos totales");
        System.out.println("4) Eliminar empleado");
        System.out.println("5) Salir");
        System.out.print("Elegí una opción: ");
    }

    private static void agregarEmpleado(){
        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();
        System.out.println("Tipo : 1) Tiempo completo  2) Por horas  3) Contratista");
        System.out.print("Elegi tipo: ");
        String tipo = sc.nextLine().trim();
        try{
            switch (tipo){
                case "1": {
                    double salario = leerDouble("Salario mensual: ");
                    empleados.add(new EmpleadoTiempoCompleto(nombre, salario));
                    System.out.println("Empleado tiempo completo agregado.");
                    break;
                }

                case "2": {
                    double valorHora = leerDouble("Valor por hora: ");
                    double horas = leerDouble("Horas trabajadas: ");
                    empleados.add(new EmpleadoPorHoras(nombre, valorHora, horas));
                    System.out.println("Empleado por horas agregado.");
                    break;
                }

                case "3": {
                    double valorHora = leerDouble("Valor por hora: ");
                    double horas = leerDouble("Horas trabajadas: ");
                    double tarifa = leerDouble("Tarifa por proyecto: ");
                    empleados.add(new EmpleadoContratista(nombre, valorHora, horas, tarifa));
                    System.out.println("Empleado contratista agregado.");
                    break;
                }

                default:
                    System.out.println("Tipo invalido. No se creo empleado.");
            }
        } catch (Exception e){
            System.out.println("Error al leer datos: " + e.getMessage());
        }
    }

    private static void listarEmpleados(){
        if (empleados.isEmpty()){
            System.out.println("No hay empleados cargados.");
            return;
        }
        System.out.println("\n--- EMPLEADOS ---");
        for(int i = 0; i < empleados.size(); i++){
            Empleado e = empleados.get(i);
            System.out.printf("%d) %s%n", i+1, e.toString());
        }
    }

    private static void mostrarPagosTotales(){
        double total = 0;
        for(Empleado e : empleados) total += e.calcularPago();
        System.out.printf("Total a pagar a todos los empleados: %.2f%n", total);
    }

    private static void eliminarEmpleado(){
        listarEmpleados();
        if(empleados.isEmpty()) return;
        int idx = leerInt("Ingresa el numero del empleado a eliminar (0 para cancelar): ");
        if(idx == 0){
            System.out.println("Cancelado.");
            return;
        }
        if (idx < 1 || idx > empleados.size()){
            System.out.println("Indice invalido.");
            return;
        }
        empleados.remove(idx - 1);
        System.out.println("Empleado eliminado.");
    }

    private static double leerDouble(String prompt){
        while(true){
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try{
                return Double.parseDouble(line);
            } catch (NumberFormatException e){
                System.out.println("Numero invalid. Intenta de nuevo.");
            }
        }
    }



    private static int leerInt(String prompt){
        while(true){
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try{
                return Integer.parseInt(line);
            }catch (NumberFormatException e){
                System.out.println("Numero invalido. Intenta de nuevo.");
            }
        }
    }
}
