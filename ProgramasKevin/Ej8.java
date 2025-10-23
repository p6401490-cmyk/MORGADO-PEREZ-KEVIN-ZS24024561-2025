import java.util.Scanner;

public class Ej8 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el capital a invertir: ");
        double capital = entrada.nextDouble();

        double ganancia = capital * 0.02;
        double total = capital + ganancia;

        System.out.println("Ganancia después de un mes: $" + ganancia);
        System.out.println("Total acumulado: $" + total);

        entrada.close();
    }
}