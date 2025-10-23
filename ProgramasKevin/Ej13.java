import java.util.Scanner;

public class Ej13 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el valor de A: ");
        double A = entrada.nextDouble();
        System.out.print("Ingrese el valor de B: ");
        double B = entrada.nextDouble();
        System.out.print("Ingrese el valor de C: ");
        double C = entrada.nextDouble();

        if (A == 0) {
            System.out.println("Error: No es una ecuación cuadrática (A = 0).");
        } else {
            double discriminante = Math.pow(B, 2) - 4 * A * C;

            if (discriminante < 0) {
                System.out.println("Error: Las raíces son imaginarias.");
            } else {
                double x1 = (-B + Math.sqrt(discriminante)) / (2 * A);
                double x2 = (-B - Math.sqrt(discriminante)) / (2 * A);

                System.out.println("Las raíces son:");
                System.out.println("x1 = " + x1);
                System.out.println("x2 = " + x2);
            }
        }

        entrada.close();
    }
}