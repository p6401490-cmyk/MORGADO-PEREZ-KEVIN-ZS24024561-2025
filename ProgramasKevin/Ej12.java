import java.util.Scanner;

public class Ej12 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese la categoría del empleado (1-4): ");
        int categoria = entrada.nextInt();
        System.out.print("Ingrese el número de horas trabajadas: ");
        double horas = entrada.nextDouble();

        double pagoHora = 0;

        switch (categoria) {
            case 1: pagoHora = 20000; break;
            case 2: pagoHora = 15000; break;
            case 3: pagoHora = 10000; break;
            case 4: pagoHora = 7500; break;
            default:
                System.out.println("Categoría inválida.");
                entrada.close();
                return;
        }

        double salario = pagoHora * horas;
        double descuentoSalud = salario * 0.072;
        double subsidio = (salario < 1000000) ? salario * 0.15 : 0;
        double salarioFinal = salario - descuentoSalud + subsidio;

        System.out.println("Salario base: $" + salario);
        System.out.println("Descuento por salud: $" + descuentoSalud);
        System.out.println("Subsidio: $" + subsidio);
        System.out.println("Salario final a pagar: $" + salarioFinal);

        entrada.close();
    }
}