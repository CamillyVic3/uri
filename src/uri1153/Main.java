package uri1153;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        if (n > 0 && n < 13) {
            int fatorial = 1;
            int i = n;
            
            while (i > 1) {
                fatorial = fatorial * i;
                i--;
            }
            
            System.out.println(fatorial);
        } 
        
        else {
            System.out.println("valor invalido");
        }
        
        sc.close();
    }
}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	