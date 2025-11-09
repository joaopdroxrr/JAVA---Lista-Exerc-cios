package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ34 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("***************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734          *");
		System.out.println("* Classe: JPQ34 - Pedir senha até aceitar         *");

		Scanner input = new Scanner(System.in);
		int senha; 
		
		do {
			System.out.println("Digite a senha: ");
			senha = input.nextInt();
			
			if (senha != 1111) {
				System.out.println("Senha incorreta. Tente novamente.");
			}
		} while (senha != 111); 
		
		System.out.println("Acesso liberado!");
		input.close();
	}

}
