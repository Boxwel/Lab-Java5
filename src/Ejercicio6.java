import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos estudiantes hay en total? ");
        int total = sc.nextInt();
        sc.nextLine();

        String presentes = "";
        String ausentes = "";

        for (int i = 1; i <= total; i++) {

            System.out.print("Nombre del estudiante " + i + ": ");
            String nombre = sc.nextLine();

            System.out.print("Presente? (si/no): ");
            String asistencia = sc.nextLine().toLowerCase();

            if (asistencia.equals("si")) {
                presentes += nombre + "\n";
            } else {
                ausentes += nombre + "\n";
            }
        }

        System.out.println("---Presentes---");
        System.out.print(presentes);

        System.out.println("---Ausentes---");
        System.out.print(ausentes);

        sc.close();
    }
}