package pctEx03;

import java.util.Scanner;

public class Ex03 {
	public static void main(String[] args) {
		
		Scanner receba = new Scanner (System.in);
		int numero = 0;
		String palavra;
		
		palavra = receba.nextLine();
		
		System.out.println("Digite uma string");
		
		int quantidade = palavra.length();
		System.out.println("Numero de caracteres" + quantidade);

		for ( int i = 0; i < quantidade; i ++) {
			char caracteres = palavra.charAt(i);

					
		if (caracteres == '1'){
		    numero++;
		  }		
	   }
	
		System.out.println("Numero de 1's :" + numero);
		receba.close();

		}
}
