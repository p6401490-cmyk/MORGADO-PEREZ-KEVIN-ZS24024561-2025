import java.util.Scanner;

public class Ej20 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el total de la compra: ");
        double totalCompra = entrada.nextDouble();

        System.out.print("Ingrese el número escogido (0 - 99): ");
        int numero = entrada.nextInt();

        double descuento;
        if (numero < 74) {
            descuento = totalCompra * 0.15;
        } else {
            descuento = totalCompra * 0.20;
        }

        double totalPagar = totalCompra - descuento;

        System.out.println("Descuento aplicado: N$" + descuento);
        System.out.println("Total a pagar: N$" + totalPagar);

        entrada.close();
    }
}