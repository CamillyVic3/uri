package uri1010;

import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
	Locale.setDefault(Locale.US);	
	Scanner sc = new Scanner(System.in);
		
	int cod1, qtd1, cod2, qtd2;					// o símbolo que aparece é um aviso do eclipse que mostra que eu declaro a variável e guardo um valor nela, mas não uso ela depois.
											   // ele suger apagar, mas não podemos, porque precisamos da informação contida nela
	double preco1, preco2, total;
	
	cod1 = sc.nextInt();
	qtd1 = sc.nextInt();
	preco1 = sc.nextDouble(); 
	
	cod2 = sc.nextInt();
	qtd2 = sc.nextInt();
	preco2 = sc.nextDouble(); 
	
	total = preco1 * qtd1 + preco2 * qtd2; 
	
	System.out.printf("VALOR A PAGAR: R$ %.2f%n", total);
		
		
	sc.close();
	}

}
