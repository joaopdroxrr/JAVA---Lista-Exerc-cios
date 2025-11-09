package Joaopedroqueiroz;

public class JPQ28 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("***********************************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734                *");
		System.out.println("* Classe: JPQ28 - Soma dos pares de 1 e 100               *");
		
		int numero = 1;
		int soma = 0;
		
		while (numero <= 100) {
			if (numero % 2 == 0) {
				soma += numero;
			}
			numero++;
		}

		System.out.println("A soma dos números pares entre 1 e 100 é: " + soma);
	}

}
