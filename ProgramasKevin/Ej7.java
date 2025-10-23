import java.util.Scanner;

public class Ej7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el total de la compra: ");
        double total = entrada.nextDouble();

        double descuento = total * 0.15;
        double totalPagar = total - descuento;

        System.out.println("Descuento: $" + descuento);
        System.out.println("Total a pagar: $" + totalPagar);

        entrada.close();
    }
}