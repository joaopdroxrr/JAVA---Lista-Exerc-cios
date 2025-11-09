package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("**********************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734   *");
		System.out.println("* Classe: JPQ12 - Tabuada de um número       *");
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Digite um número para ver sua tabuada: ");
		int numero = input.nextInt();
		
		
		System.out.println("\n Tabuada do "+numero + ":");
		
		for (int i = 1; i <= 10; i++) {
			int resultado = numero * i;
			
			System.out.println(numero + "x" + i + " =" + resultado );
		}

		input.close();		

	}

}
