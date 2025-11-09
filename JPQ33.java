package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ33 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("***************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734          *");
		System.out.println("* Classe: JPQ33 - menu                            *");

		
		Scanner entrada = new Scanner(System.in);
		int opcao;
		
		do {
			System.out.println("\n==== MENU ====");
			System.out.println("1 = Mensagem");
			System.out.println("2 - Sair");
			System.out.println("Escolha um aopção: ");
			opcao = entrada.nextInt();
			
			if (opcao == 1) {
				System.out.println("Você escolheu a mensagem!");
				
			} else if (opcao == 2) {
				System.out.println("saindo do programa...");
			} else {
				System.out.println("Opção inválida! Tente novamente.");
			}
			
			System.out.println();
				
		}
	}
}
	


