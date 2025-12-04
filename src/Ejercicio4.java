import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double saldo = 1000;
        int opcion;

        do {
            System.out.println("\n---Cajero automatico---");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Depositar dinero");
            System.out.println("4. Salir");
            System.out.print("Elegir opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Saldo actual es: $" + saldo);
                    break;

                case 2:
                    System.out.print("Cantidad a retirar: ");
                    double retiro = sc.nextDouble();

                    if (retiro <= saldo) {
                        saldo -= retiro;
                        System.out.println("Retiro exitoso, ahora tienes: $" + saldo);
                    } else {
                        System.out.println("Saldo insuficiente.");
                    }
                    break;

                case 3:
                    System.out.print("Cantidad a depositar: ");
                    double deposito = sc.nextDouble();
                    saldo += deposito;
                    System.out.println("Deposito exitoso, ahora tienes: $" + saldo);
                    break;

                case 4:
                    System.out.println("Gracias por usar el cajero.");
                    break;

                default:
                    System.out.println("Opcion desconocida.");
            }

        } while (opcion != 4);

        sc.close();
    }
}
