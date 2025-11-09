package Joaopedroqueiroz ;

import java.util.Scanner;

public class JPQ20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("**************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734   *");
		System.out.println("* Classe: JPQ20 - Número de Fibonacci            *");
		
		Scanner entrada = new Scanner(System.in);
		int n, primeiro = 0, segundo = 1, proximo;
		
		System.out.println("Digite o número de termos: ");
		n = entrada.nextInt();
		
		System.out.println("Sequência de Fibonacci com " + n + "termos: ");
		
		for (int i = 1; i <= n; i++) {
			System.out.println(primeiro + " ");
			proximo = primeiro + segundo;
			primeiro = segundo;
			segundo = proximo;
		}
		
		entrada.close();

	}

}
