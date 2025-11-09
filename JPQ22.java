package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("**************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734        *");
		System.out.println("* Classe: JPQ22 - Soma de números até zero       *");

		Scanner entrada = new Scanner(System.in);
		
		int numero;
		int soma = 0;
		
		do {
			System.out.println("Digite um número:  (0 para sair) ");
			numero = entrada.nextInt();
			soma += numero;
		} while (numero != 0);
		
		System.out.println("A soma dos números é: " + soma);
		
		entrada.close();
	}

}
