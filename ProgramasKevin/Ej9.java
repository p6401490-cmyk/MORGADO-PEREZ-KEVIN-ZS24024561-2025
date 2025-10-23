import java.util.Scanner;

public class Ej9 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese su salario actual: ");
        double salario = entrada.nextDouble();

        double nuevoSalario = salario * 1.25;

        System.out.println("Su nuevo salario es: $" + nuevoSalario);

        entrada.close();
    }
}