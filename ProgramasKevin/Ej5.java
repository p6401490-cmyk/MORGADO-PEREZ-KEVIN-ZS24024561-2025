import java.util.Scanner;

public class Ej5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese la temperatura en grados centígrados: ");
        double centigrados = entrada.nextDouble();

        double fahrenheit = (centigrados * 9/5) + 32;
        double kelvin = centigrados + 273.15;

        System.out.println("Temperatura en Fahrenheit: " + fahrenheit);
        System.out.println("Temperatura absoluta (Kelvin): " + kelvin);

        entrada.close();
    }
}