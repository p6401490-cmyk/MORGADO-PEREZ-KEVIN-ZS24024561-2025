import java.util.Scanner;

public class Ej11 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el primer valor: ");
        double a = entrada.nextDouble();
        System.out.print("Ingrese el segundo valor: ");
        double b = entrada.nextDouble();
        System.out.print("Ingrese el tercer valor: ");
        double c = entrada.nextDouble();

        if (a == b && b == c) {
            System.out.println("Los tres valores son iguales.");
        } else {
            double mayor = Math.max(a, Math.max(b, c));
            double menor = Math.min(a, Math.min(b, c));
            double promedio = (a + b + c) / 3;

            System.out.println("El mayor valor es: " + mayor);
            System.out.println("El menor valor es: " + menor);
            System.out.println("El promedio es: " + promedio);
        }

        entrada.close();
    }
}