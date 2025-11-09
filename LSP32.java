package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ32 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734         *");
		System.out.println("* Classe: JPQ32 - Tabuada                         *");
		
		Scanner entrada = new Scanner(System.in);
		
		int numero;
		int i = 1;
		
		System.out.println("Digite um número para ver a tabuada: ");
		numero = entrada.nextInt();
		
		System.out.println("\nTabuada do " + numero + " : ");
		
		while (i <= 10) {
			System.out.println(numero + " x " + i + " = " + (numero * i));
			i++;
		}
entrada.close();
	}

}
