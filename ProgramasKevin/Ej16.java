import java.util.Scanner;

public class Ej16 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int n = entrada.nextInt();

        if (n % 2 == 0)
            System.out.println("El número " + n + " es PAR.");
        else
            System.out.println("El número " + n + " es NON.");

        entrada.close();
    }
}