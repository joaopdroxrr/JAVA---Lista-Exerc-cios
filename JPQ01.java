
package Joãopedroqueiroz;

import java.util.Scanner;

public class JPQ01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734         *");
		System.out.println("* Classe: JPQ01 - Numero positivo ou negativo - if *");
		
		
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite um número: ");
		double numero = scanner.nextDouble();
		
		if (numero > 0) {
			System.out.println("O número é positivo.");
		} else if (numero < 0) {
			System.out.println("O número é negativo");
		}
			
scanner.close();
	}

}
