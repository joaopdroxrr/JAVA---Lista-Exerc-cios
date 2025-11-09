package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ37 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("********************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734               *");
		System.out.println("* Classe: JPQ37 - Soma até o número ser múltiplo de 10 *");
		
		Scanner input = new Scanner(System.in);
		int numero;
		int soma = 0;
		
		do {
			System.out.println("Digite um número: ");
			numero = input.nextInt();
			soma += numero;
		} while (numero % 10 != 0);
		
		System.out.println("Você digitou um múltiplo de 10!");
		System.out.println("A soma total dos números digitados é: " + soma );
		

		input.close();
	}

}
