import java.util.Scanner;

public class Programa2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = (int)(Math.random() * 100) + 1;
        
        System.out.println("Juego de adivinar el numero");
        System.out.println("Tiene 7 oportunidades para adivinar el numero\n");
        for(int i = 1; i<=7; i++){
            System.out.println(i + " oportunidad: ");
            int numero = scanner.nextInt();
            scanner.nextLine();

            if(numero == num){
                System.out.println("Gano!!!! el numero era " + num);
                break;
            } else if (numero > num){
                System.out.println("El numero es mas bajito");
            } else if (numero < num){
                System.out.println("El numero es mas alto");
            }
        }
        scanner.close();
    }
}
