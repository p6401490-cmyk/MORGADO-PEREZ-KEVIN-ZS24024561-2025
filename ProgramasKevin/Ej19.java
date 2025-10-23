import java.util.Scanner;

public class Ej19 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el presupuesto anual del hospital: ");
        double presupuesto = entrada.nextDouble();

        double ginecologia = presupuesto * 0.40;
        double traumatologia = presupuesto * 0.30;
        double pediatria = presupuesto * 0.30;

        System.out.println("\nDistribución del presupuesto:");
        System.out.println("Ginecología: N$" + ginecologia);
        System.out.println("Traumatología: N$" + traumatologia);
        System.out.println("Pediatría: N$" + pediatria);

        entrada.close();
    }
}