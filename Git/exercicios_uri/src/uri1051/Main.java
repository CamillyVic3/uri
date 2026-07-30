package uri1051;

public class Main {
	
	public static void main(String[] args) {
		
		//Somar 3 numeros e se a soma for > 10, entao deve mostar no console a palavra maçã
	    //Somar 3 numeros e se a soma for < 10, entao deve mostar no console a palavra banana
		
		//Entrada	
		int a;
		int b;
		int c;
		
		int soma;
		String textoPalavraDaSorte = "Frase da Sorte: "; 
		
		a = 5;
		b = 4;
		c = 1;
		
		//Processamento + saida
		soma = a + b + c;
		
		System.out.println("Soma: " + soma);
		
		if (soma > 10) {
		    System.out.println(textoPalavraDaSorte + "Maçã!");
		} else {
		    System.out.println(textoPalavraDaSorte + "Banana!");
		}
	
	}
}
