import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Numero de notas ");
        int cantidad = sc.nextInt();

        double suma = 0;

        for (int i = 1; i <= cantidad; i++) {
            System.out.print("Ingresar nota " + i + ": ");
            double nota = sc.nextDouble();
            suma += nota;
        }

        double promedio = suma / cantidad;

        System.out.println("\nPromedio final: " + promedio);

        if (promedio < 6) {
            System.out.println("Resultado: Reprobado");
        } else if (promedio < 8) {
            System.out.println("Resultado: Aprobado");
        } else {
            System.out.println("Resultado: Excelente");
        }

        sc.close();
    }
}
