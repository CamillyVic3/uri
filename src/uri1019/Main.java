package uri1019;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		int N, horas, resto, minutos, segundos; 
// camilly
		
		N = sc.nextInt();
		
		horas = N / 3600;
		resto = N % 3600; // o símbolo de % é de módulo, que pega o resto da divisão. 
		
		minutos = resto / 60; 
		segundos = resto % 60; 
		
		System.out.println(horas + ":" + minutos + ":" + segundos);
		
		sc.close();
	}

}
