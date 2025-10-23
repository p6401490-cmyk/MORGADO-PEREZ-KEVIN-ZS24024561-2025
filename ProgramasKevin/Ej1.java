import java.util.Scanner;

public class Ej1 {
     public static void main(String[] args) {

	Double metros, pies, pulgadas;
	
	Scanner sc = new Scanner(System.in);
	System.out.println(
	"Introduce la cantidad de metros: ");
	metros = sc.nextDouble();

	double pies = metros * 3.28084;
        double pulgadas = metros * 39.3701;

        System.out.printf(
	"%.2f pies son equivalentes a: ", pies);
        System.out.printf("%.2f pulgadas: ", pulgadas);

        sc.close();

	
}
}
