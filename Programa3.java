import java.util.Scanner;

public class Programa3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double ventaAcu = 0.0;
        double venta = 0.0;
        double ventaMayor = 0.0;
        int dia = 0;

        for(int i = 1; i <=7 ; i++){
            System.out.println("Ingrese las ventas del dia " + i + ": ");
            venta = scanner.nextDouble();
            if(venta > ventaMayor){
                ventaMayor = venta;
                dia = i;
            }
            ventaAcu += venta;
        }

        double ventasProm = ventaAcu / 7;

        System.out.println("El dia " + dia + " fue el que tuvo mas ventas con un total de: " + ventaMayor);
        System.out.println("El promedio de las ventas fue de: " + ventasProm);
        scanner.close();
    }
}
