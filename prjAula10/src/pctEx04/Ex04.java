package pctEx04;

import java.util.Scanner;

public class Ex04 {

	public static void main(String[] args) {
		Scanner receba = new Scanner (System.in);
		
		System.out.println("Digite uma String");
			String palavra = receba.nextLine();
			String invertida = new StringBuilder(palavra).reverse().toString();
			System.out.println(invertida);
		receba.close();
		}
		
	}

