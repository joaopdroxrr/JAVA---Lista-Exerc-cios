package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ35 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***************************************************");
		System.out.println("* Aluno:João Pedro Queiroz Xavier - RA:0023734          *");
		System.out.println("* Classe: JPQ35 - Numero positivo obrigatorio     *");
		
		Scanner input = new Scanner(System.in);
		int numero;
		
		do {
			System.out.println("Digite um número positivo: ");
			numero = input.nextInt();
			
			if (numero <= 0) {
				System.out.println("Número inválido! Tente novamente");
			}
		} while (numero <= 0);
	
		System.out.println("Número válido digitado: " + numero);
		
		input.close();
		
	}

}
