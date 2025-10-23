import java.util.Scanner;

public class Ej6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el número de hombres: ");
        int hombres = entrada.nextInt();

        System.out.print("Ingrese el número de mujeres: ");
        int mujeres = entrada.nextInt();

        int total = hombres + mujeres;

        double porcentajeH = (hombres * 100.0) / total;
        double porcentajeM = (mujeres * 100.0) / total;

        System.out.println("Porcentaje de hombres: " + porcentajeH + "%");
        System.out.println("Porcentaje de mujeres: " + porcentajeM + "%");

        entrada.close();
    }
}