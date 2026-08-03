package uri1040;

import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		float n1 = sc.nextFloat();
		float n2 = sc.nextFloat();
		float n3 = sc.nextFloat();
		float n4 = sc.nextFloat();
		
		float media = (n1 * 2f + n2 * 3f + n3 * 4f + n4 * 1f) / 10f;    
		System.out.printf("Media: %.1f%n", media);
					
		if (media >= 7f) {
			System.out.println("Aluno aprovado.");
		}
		
		else if (media < 5f) {
			System.out.println("Aluno reprovado.");
		}
		
		else {
			System.out.println("Aluno em exame.");
			float notaExame = sc.nextFloat();
			System.out.printf("Nota exame: %.1f%n", notaExame);
			float mediaFinal = (notaExame + media) / 2f;
			
			if (mediaFinal >= 5f) {
				System.out.println("Aluno aprovado.");
			}
		
			else { 
				System.out.println("Aluno reprovado.");
			}
		
		System.out.printf("Media final: %.1f%n", mediaFinal);
		
		}
		
		/*	o 'f' ao lado dos números significa que ele é tipo float. se o valor decimal estivesse sem nenhum sufixo (tipo .0), o compilador
		entenderia que é um double (porque é o tipo padrão para ponto flutuante), e daria erro no código porque as variaveis são declaradas como 
		FLOAT. 
		sem o 'f', o java trataria 2.0 como double. como double é "maior" que float, isso geraria erro de compilação (não pode multiplicar 
		float por double e guardar em float sem cast explícito). o sufixo 'f' força os números a serem float, evitando o erro. */
		
		sc.close();
	}

}
