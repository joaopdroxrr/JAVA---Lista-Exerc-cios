package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("**************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734        *");
		System.out.println("* Classe: JPQ23 - Senha correta                  *");
		
		Scanner entrada = new Scanner(System.in);
		String senhaCorreta ="0023827";
		String senhaDigitada;
		
		do {
			System.out.println("Digite a senha: ");
			senhaDigitada = entrada.nextLine();
			
			if (!senhaDigitada.equals(senhaCorreta)) {
				System.out.println("Senha incorreta! Tente novamente.");
			}
		} while (!senhaDigitada.equals(senhaCorreta));
		
		System.out.println("Acesso permitido!");
		entrada.close();

	}

}
