import java.util.Scanner;

public class Ej3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = entrada.nextInt();

        double pulsaciones = (220 - edad) / 10.0;

        System.out.println("El número de pulsaciones por cada 10 segundos de ejercicio es: " + pulsaciones);
        
        entrada.close();
    }
}