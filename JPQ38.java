package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ38 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("*****************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734            *");
		System.out.println("* Classe:JPQ38 - Confirmar saida com s             *");

	
		Scanner input = new Scanner(System.in);
		char opcao;
		
		do {
			 System.out.println("===== MENU =====");
	            System.out.println("1 - Ver mensagem");
	            System.out.println("2 - Outra opção");
	            System.out.println("S - Sair");
	            System.out.print("Escolha uma opção: ");
	            opcao = input.next().toLowerCase().charAt(0);
	            
	            switch (opcao) {
	            case '1':
	            	System.out.println("Você escolheu a opçao 1!");
	            	break;
	            case '2':
	            	System.out.println("Você escolheu a opçao 2!");
	            	break;
	            case 's':
	            	System.out.println("Saindo do programa...");
	            	break;
	            	default:
	            	System.out.println("Opção inválida! Tente novamente. ");
	            	
	            
	            }
	            System.out.println();
		} while (opcao != 's');
		
		input.close();
	}

}
