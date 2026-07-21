package uri1011;

import java.util.Locale;
import java.util.Scanner;

		public class Main {

			public static void main(String[] args) {
			
				Scanner sc = new Scanner(System.in);
				Locale.setDefault(Locale.US);
				
				double raio, pi, volume; // dessa forma não está errado, mas no exercício só aceitou: 
																										// double raio, volume;
																										// double pi = 3.14159;
				raio = sc.nextDouble(); 
				pi = 3.14159; 
				
				volume = (4.0/3.0) * pi * Math.pow(raio, 3);
				
				System.out.printf("VOLUME = %.3f\n ", volume);
				
				
			sc.close();	
			}

		}
	


