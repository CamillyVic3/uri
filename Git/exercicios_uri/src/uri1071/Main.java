package uri1071;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int x = sc.nextInt();  				// essas variáveis podem não estar ordenadas e a conta dar 0. estão é preciso fazer um if 
		int y = sc.nextInt();
		
		
		int min, max;
		if (x < y) {
			min = x;
			max = y;
		}
		else {
			min = y;
			max = x;	
		}
	
		int soma = 0;
		for (int i = min + 1; i < max; i++) {		// i = i+1 porque o valor de i não entra na soma.
		if (i % 2 != 0) {
			soma = soma + 1;
			}
		}
		
		System.out.println(soma);
		
		
		
		sc.close();
		}

	}