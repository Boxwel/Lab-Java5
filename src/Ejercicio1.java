import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        int total = 0;

        do {
            System.out.println("=====Carta=====");
            System.out.println("1. Salchipapa = 50");
            System.out.println("2. Maicitos = 30");
            System.out.println("3. Hamburguesa = 60");
            System.out.println("4. Patacon = 20");
            System.out.println("5. Pagar");
            System.out.println("Elige del 1-5");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    total += 50;
                    System.out.println("Salchipapa agregada");
                    break;
                case 2:
                    total += 30;
                    System.out.println("Maicitos agregados");
                    break;
                case 3:
                    total += 60;
                    System.out.println("Hamburguesa agregada");
                    break;
                case 4:
                    total += 20;
                    System.out.println("Patacon agregado");
                    break;
                case 5:
                    System.out.println("Saliendo");
                default:
                    System.out.println("Numero invalido");
            }
            System.out.println("\n Total: "+ total);
        } while (opcion != 5);
        System.out.println("\n Total a pagar: "+ total);
        System.out.println("Con cuanto vas a pagar? ");
        int pago = sc.nextInt();

        if (pago >= total) {
            int devuelta = pago - total;
            System.out.println("Su devuelta es: "+ devuelta);
        } else {
            System.out.println("Dinero insuficiente");
        }
        System.out.println("Compra completada");
    }
}
