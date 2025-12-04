import java.util.Random;
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String letras = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        String numeros = "0123456789";
        String especiales = "=!*/-?";
        String base = letras + numeros + especiales;

        System.out.print("Numero de caracteres: ");
        int longitud = sc.nextInt();

        StringBuilder clave = new StringBuilder();

        for (int i = 0; i < longitud; i++) {
            int index = random.nextInt(base.length());
            clave.append(base.charAt(index));
        }

        System.out.println("Clave: " + clave);

        sc.close();
    }
}
