import java.util.Scanner;

public class Ej14 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double totalComision = 0;

        for (int i = 1; i <= 4; i++) {
            System.out.print("Ingrese el valor de la venta " + i + ": ");
            double venta = entrada.nextDouble();
            double comision = 0;

            if (venta <= 10000000) {
                comision = venta * 0.02;
            } else if (venta > 10000000 && venta < 15000000) {
                comision = venta * 0.04;
            } else {
                comision = venta * 0.10;
            }

            System.out.println("Comisión por la venta " + i + ": $" + comision);
            totalComision += comision;
        }

        System.out.println("Total de comisiones del mes: $" + totalComision);

        entrada.close();
    }
}