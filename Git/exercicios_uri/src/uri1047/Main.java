package uri1047;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int horaInicial = sc.nextInt();
		int minutoInicial = sc.nextInt();
		int horaFinal = sc.nextInt();
		int minutoFinal = sc.nextInt();
		
		int instanteInicial = horaInicial * 60 + minutoInicial; 				// transformando as horas em minutos 
		int instanteFinal = horaFinal * 60 + minutoFinal; 
		
		int duracao;
		if (instanteInicial < instanteFinal) {
			duracao = instanteFinal - instanteInicial;				// caso normal. ex: jogo começou às 8h e terminou ás 10h. 
			
		}
		
		else {
			duracao = (24 * 60 - instanteInicial) + instanteFinal; 		// caso tenha virado o dia (jogo passou da meia noite). o que significa que tem que calcular quanto falava para acabar o dia (24*60 - instI)
																	   // e soma com o que já passou do novo dia (instF)	
			
		}
		
		
		// voltar de minutos para hora:minuto
		
		int duracaoHoras = duracao / 60;		// divisão inteira: quantas horas cabem
		int duracaoMinutos = duracao % 60;	   // resto: quantos minutos sobram
		
		
		System.out.println("O JOGO DUROU " + duracaoHoras + " HORA(S) E " + duracaoMinutos + " MINUTO(S)");
		
		
	sc.close();
	}
	

}
