package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("**********************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734   *");
		System.out.println("* Classe: JQP10 - Ano bissexto               *");
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Digite um ano: ");
		int ano = input.nextInt();
		
		if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
			System.out.println(ano + "É um ano bissexto.");
		} else {
			System.out.println(ano + "Não é um bissexto.");
		}
		
		input.close();

	}

}
