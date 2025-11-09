package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("***********************************************");
		System.out.println("* Aluno: Laryssa de Souza Paz - RA:0023827    *");
		System.out.println("* Classe: JPQ15- Fatorial de um número        *");
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Digite um número para caulcular o fatorial: ");
		int numero = input.nextInt();
		
		int fatorial = 1;
				for (int i = 1; i <= numero; i++) {
					fatorial *=1;
				}
		System.out.println("O fatorial de " + numero + "é" + fatorial);

		input.close();
	}

}
