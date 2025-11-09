package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ27 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***********************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734                 *");
		System.out.println("* Classe: JPQ27 - Quantidade de números ímpares digitados *");

		Scanner entrada = new Scanner(System.in);
		int numero, contador = 1, impares = 0;
		
		while(contador <= 10) {
			System.out.println("Digite o " + contador + " º número: ");
			numero = entrada.nextInt();
			
			
			if (numero % 2 != 0) {
				impares++;
			}
			
			contador++;
			
			}
		
		System.out.println("Quantidade de números ímpares digitados: " + impares);

		entrada.close();
	}

}
