package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("****************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734          *");
		System.out.println("* Classe: JPQ24 - Verificar se um número é pisitivo*");
		
		Scanner entrada = new Scanner(System.in);
		int numero;
		
		do {
			System.out.println("Digite um número: ");
			numero = entrada.nextInt();
			
			if (numero <= 0) {
				System.out.println("Número não é positivo. Tente novamente.");
			}
		} while (numero <= 0);
		
		System.out.println("Número positivo digitado: " + numero);
		
		entrada.close();

	}

}
