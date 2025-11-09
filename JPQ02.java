package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**********************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734  *");
		System.out.println("* Classe: JPQ02 - Par ou impar               *");
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite um número inteiro: ");
		int numero = scanner.nextInt();
		
		if (numero % 2 == 0) {
			System.out.println("O número é par.");
		} else {
			System.out.println("O número é impar.");
		}
		
scanner.close();
	}

}
