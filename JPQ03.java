package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("**********************************************");
		System.out.println("* Aluno:João Pedro Queiroz Xavier - RA:0023734    *");
		System.out.println("* Classe: JPQ3 - Maior de dois números      *");
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite o primeiro número: ");
		double numero1 = scanner.nextDouble();
		
		System.out.println("Digite o segundo número: ");
		double numero2 = scanner.nextDouble();
		
		if(numero1 > numero2) {
			System.out.println("O maior número é: " + numero1);
			
		} else if (numero2 > numero1) {
			System.out.println("O maior número é: " + numero2 );
			
		} else {
			System.out.println("Os dois números são iguais.");
		}
	scanner.close();	
	}

}
