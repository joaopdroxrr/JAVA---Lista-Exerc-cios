package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("**********************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734     *");
		System.out.println("* Classe: JPQ04 - Pode votar?                *");

		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite sua idade: ");
		int idade = scanner.nextInt();
		
		if (idade >= 18) {
			System.out.println("Você pode votar! =)");
		} else {
			System.out.println("Você ainda não pode votar! =(");
		}
		
		scanner.close();
	}

}
