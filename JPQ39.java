package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ39 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		System.out.println("*****************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734           *");
		System.out.println("* Classe:JPQ39 - Validar número entre 1 e 5        *");
		
		Scanner input = new Scanner(System.in);
		int numero;
		
		do {
			System.out.println("Digite um número entre 1 e 5: ");
			numero = input.nextInt();
			
			if (numero < 1 || numero > 5) {
				System.out.println("Número inválido! Tente novamente.");
			}
			
		} while (numero < 1 || numero > 5);
		
		System.out.println("Númro válido digitado: " + numero);
		input.close();
	}

}
