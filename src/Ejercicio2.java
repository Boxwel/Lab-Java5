import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresar precio: ");
        double precio = sc.nextDouble();

        System.out.println("\nDescuentos\n");
        for (int descuento = 10; descuento <= 50; descuento += 10) {
            double precioDescuento = precio - (precio * descuento / 100);
            System.out.println(descuento + "% de descuento: $" + precioDescuento);
        }
    }
}
