import java.util.Scanner;

public class Ej17 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int n = entrada.nextInt();
        boolean esPrimo = true;

        if (n <= 1) {
            esPrimo = false;
        } else {
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
        }

        if (esPrimo)
            System.out.println("El número " + n + " es PRIMO.");
        else
            System.out.println("El número " + n + " NO es primo.");

        entrada.close();
    }
}