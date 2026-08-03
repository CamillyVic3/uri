package uri1017;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int tempo, velocidadeMedia;

        tempo = sc.nextInt(); 
        velocidadeMedia = sc.nextInt();

        double distanciaTotal = velocidadeMedia * tempo; 
        double litrosTotais = distanciaTotal / 12; 
       
     
        System.out.printf("%.3f%n", litrosTotais);

        sc.close();
    }
}