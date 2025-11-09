package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ40 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("*************************************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734                               *");
		System.out.println("* Classe: JPQ40 -  Ler números e mostrar o maior (até digitar negativo) *");
		
		 Scanner input = new Scanner(System.in);
	        int numero;
	        int maior = Integer.MIN_VALUE;
	        
	        do {
	        	System.out.println("Digite um número (negativo para sair) : ");
	        	numero = input.nextInt();
	        if (numero >= 0 && numero > maior) {
	        	
	        }
	        
	        } while (numero >= 0);
	        
	        if (maior == Integer.MIN_VALUE) {
	        	System.out.println("Nenhum número positivo foi digitado.");
	        } else {
	        	System.out.println("O maior número digitado foi: " + maior);
	        	
	        }
	        input.close();

	}

}
