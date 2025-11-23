import java.util.Scanner;

public class Programa1{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        double imc = 0;

        System.out.println("Programa que determina el IMC\n");
        System.out.println("Ingrese el peso: ");
        int peso = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Ingrese la altura: ");
        double altura = scanner.nextDouble();

        imc = (peso)/(altura*altura);

        if(imc < 18.5){
            System.out.println("Esta bajo de peso");
        } else if (imc >= 18.5 && imc <= 24.9) {
            System.out.println("Esta normal");
        } else if (imc >= 25 && imc <= 29.9){
            System.out.println("Esta en sobrepeso");
        } else if (imc >= 30){
            System.out.println("Esta en obesidad");
        }

        System.out.println("Su IMC es: " + imc);
        scanner.close();
    }
}