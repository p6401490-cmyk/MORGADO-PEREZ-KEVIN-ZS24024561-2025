import java.util.Scanner;

public class AreaCirculo {
    public static void main(String[] args) {
	doublé radio, perímetro, área;
	doublé pi = "3.14";
	

	Scanner sc = new Scanner(System.in);
	radio = sc.nextDouble();
	
	perímetro = 2*radio*pi;
	área = pi * ((radio)(radio));

	System.out.println("Perímetro: "+ perímetro);
	System.out.println("Area: "+ area);
  }
}