import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;

        System.out.print("Numero del 1-10: ");
        numero = sc.nextInt();

        while (numero < 1 || numero > 10) {
            System.out.print("Numero invalido: ");
            numero = sc.nextInt();
        }

        System.out.println("\n---TABLA DEL " + numero + "---");
        int i = 1;
        while (i <= 10) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        }

        sc.close();
    }
}

