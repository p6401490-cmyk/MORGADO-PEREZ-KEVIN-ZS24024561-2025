import java.util.Scanner;

public class Ej9 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese la calificación de la primera materia: ");
        double m1 = entrada.nextDouble();

        System.out.print("Ingrese la calificación de la segunda materia: ");
        double m2 = entrada.nextDouble();

        System.out.print("Ingrese la calificación de la tercera materia: ");
        double m3 = entrada.nextDouble();

        double promedio = (m1 + m2 + m3) / 3;

        System.out.println("El promedio general es: " + promedio);

        entrada.close();
    }
}