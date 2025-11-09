package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("***********************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734                 *");
		System.out.println("* Classe: JPQ29 - Contar dígitos de um número             *"); 
		
		Scanner entrada = new Scanner(System.in); 
		int numero;
		int contador = 0;
		
		System.out.println("Digite um número positivo: ");
		numero = entrada.nextInt();
		
		if (numero == 0) {
			contador = 1;
		} else {
			while (numero > 0) {
				numero = numero / 10;
				contador++;
			}
		}
		
		System.out.println("O número tem " + contador + " dígitos. ");
		entrada.close();
	}

}
