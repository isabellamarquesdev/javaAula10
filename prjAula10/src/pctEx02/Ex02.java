package pctEx02;

import java.util.Scanner;

public class Ex02 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);
		String palavra;
		String palavraInv = "";
		System.out.println("Digite uma String");
		palavra = receba.nextLine();

		
		for (int i = palavra.length() - 1; i >= 0; i--) {
			palavraInv += palavra.charAt(i);
		
			if (palavra == palavraInv) {
				System.out.println("É um palíndromo"); 
			} else {
				System.out.println("Não é um palíndromo");
			}
		System.out.println(palavraInv);
	
      
	}
		
	}
}

