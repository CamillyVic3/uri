package uri1014;

import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner (System.in);
		
		int distancia;
		double combustivel;
		double consumoTotal;
		
		
		distancia = sc.nextInt();
		combustivel = sc.nextDouble(); 
		
		consumoTotal = distancia / combustivel;
		
		System.out.printf("%.3f km/l%n", consumoTotal); 
		
		
		

sc.close();
	}

}
