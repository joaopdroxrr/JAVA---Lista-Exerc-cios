package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("**************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734         *");
		System.out.println("* Classe: JPQ26 - Número primo                   *");

		Scanner entrada = new Scanner(System.in);
		int numero, i = 1, divisores = 0;
		
		System.out.println("Digite um número: ");
		numero = entrada.nextInt();
		
		while (i <= numero) {
			if (numero % i == 0) {
				divisores++;
			}
			i++;
		}
		
		if (divisores == 2) {
			System.out.println(numero + " é primo.");
		} else {
			System.out.println(numero + " não é primo");
		}
		
		entrada.close();
	}

}
