package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("********************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734  *");
		System.out.println("* Classe: JPQ05 - Notas e aprovação        *");
		
		Scanner entrada = new Scanner(System.in);
		
		double nota1, nota2, media;
		
		System.out.println("Digite a primeira nota: ");
		nota1 = entrada.nextDouble();
		
		System.out.println("Digite a segunda nota: ");
		nota2 = entrada.nextDouble();
		
		media = (nota1 + nota2) /2;
		
		System.out.println("Média: " + media);
		
		if (media >= 7) {
			System.out.println("Aprovado!");
	
		} else if (media >=5) {
			System.out.println("Recuperação!");
			
		} else {
			System.out.println("Recupeção");
		}
		entrada.close();
}
	 

}
