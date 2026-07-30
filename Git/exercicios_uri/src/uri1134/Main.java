package uri1134;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int alcool = 0;
		int gasolina = 0;
		int diesel = 0;
		
		int tipo = sc.nextInt();
		
		while (tipo != 4) {
			if (tipo == 1) {
				alcool = alcool + 1;
			}
			else if (tipo == 2) {
				gasolina = gasolina + 1;
			}
			else if (tipo == 3) {
				diesel = diesel + 1;
			}
			
			tipo = sc.nextInt();
		}

		System.out.println("MUITO OBRIGADO");
		System.out.println("Alcool: " + alcool);
		System.out.println("Gasolina: " + gasolina);
		System.out.println("Diesel: " + diesel);
		
		sc.close();
	}
}


	/* int n = sc.nextInt();
		
		while (n > 0) {
			System.out.println("MUITO OBRIGADA");
		}
		
		if (n = 1) {
			System.out.println("1.Álcool");
		}
		
		else if (n = 2) {
			System.out.println("2.Gasolina");
		}
		else if (n = 3) {
			System.out.println("3.Diesel");
		}
		else if (n = 4) {
			System.out.println("4.Fim");
		}
		else {
			int n = sc.nextInt();
		}
		
		
		sc.close();
	}

} */
