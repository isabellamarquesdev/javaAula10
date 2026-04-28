package pctEx01;

import java.util.Scanner;

public class Ex01 {

	public static void main(String[] args) {
		
		Scanner receba = new Scanner(System.in);
		System.out.println("Digite uma palavra");
		String palavra;
	    palavra = receba.nextLine();
	    
	    String palavraMaiusculo = palavra.toUpperCase();
	    
	    int vogais = 0;
	    
	    int numerocaracteres = palavra.length();
	    System.out.println("A palavra tem " + palavra.length() + " caracteres");
	    
	  
	    System.out.println("A palavra em maiúsculo é " + palavraMaiusculo );
	    numerocaracteres = receba.nextInt();
	     
	    for (int i = 0; i < numerocaracteres; i++) {
            char caracteres = palavraMaiusculo.charAt(i);

            if (caracteres == 'A' || caracteres == 'E' || caracteres == 'I' || caracteres == 'O' || caracteres == 'U'){
                vogais++;
	    
                System.out.println("Número de vogais: " + vogais);
                receba.close();
            }
            
            }
	    }
}
