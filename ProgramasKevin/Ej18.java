import java.util.Scanner;

public class Ej18 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese la duración de la llamada en minutos: ");
        int minutos = entrada.nextInt();

        double total;

        if (minutos <= 3) {
            total = 10.0;
        } else {
            total = 10.0 + (minutos - 3) * 1.0;
        }

        System.out.println("El total a pagar por la llamada es: N$" + total);

        entrada.close();
    }
}