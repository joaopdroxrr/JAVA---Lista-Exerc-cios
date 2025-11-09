package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("**************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734        *");
		System.out.println("* Classe: JPQ25 - Tabuada                        *");
		
		Scanner entrada = new Scanner(System.in);
		int numero, i = 1;
		
		System.out.println("Digite um número para ver a tabuada: ");
		numero = entrada.nextInt();
		
		System.out.println("Tabuada de " + numero + ":");
		
		while (i <= 10) {
			System.out.println(numero + " X " + i + " = " + (numero * i));
			i++;
		}
		
		entrada.close();

	}

}
