import java.util.Scanner;

public class Ej4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Ingrese su año de nacimiento: ");
        int anioNacimiento = entrada.nextInt();
        
        System.out.print("Ingrese el año actual: ");
        int anioActual = entrada.nextInt();
        
        int edad = anioActual - anioNacimiento;
        
        System.out.println("Su edad es: " + edad + " años.");
        
        entrada.close();
    }
}



