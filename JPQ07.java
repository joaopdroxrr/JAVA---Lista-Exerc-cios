package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ07

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734  
		System.out.println("* Classe: JPQ Triângulo Válido        * ");
		
		Scanner entrada = new Scanner (System.in);
		
		double lado1, lado2, lado3;
		
		System.out.println("Digite o primeiro lado: ");
		lado1 = entrada.nextDouble();
		
		System.out.println("Digite o segundo lado: ");
		lado2 = entrada.nextDouble();
		
		System.err.println("Digite o terceiro lado: ");
		lado3 = entrada.nextDouble();
		
		
		if (lado1 < lado2 + lado3 && lado2 < lado1 + lado3 && lado3 < lado1 + lado2) {
			System.out.println("Os lados formam um triângulo!");
			
			
			if (lado1 == lado2 && lado2 == lado3) {
				System.out.println("Triângulo Equilatero (todos os lados iguais ).");
			} else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
				System.out.println("Triângulo Isóceles (dois lados iguais).");
			} else {
				System.out.println("Triângulo Escaleno (todos os lados diferentes).");
			}
			
		} else {
			System.out.println(" Os lados NÃO formam um triângulo.");
				
		
	}
		entrada.close();
		
	}

}
