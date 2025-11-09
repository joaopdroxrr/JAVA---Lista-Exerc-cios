package Joaopedroqueiroz;

import java.util.Scanner;

public class JPQ09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("***********************************************");
		System.out.println("* Aluno: João Pedro Queiroz Xavier - RA:0023734   *");
		System.out.println("* Classe: JPQ09-Ordem crescente (três números)*");
		
		Scanner entrada = new Scanner(System.in);
		
		int a,b.c;
		
		System.out.println("Digite o primeiro número: ");
		a = entrada.nextInt();
		
		System.out.println("Digite o segundo número: ");
		b = entrada.nextInt();
		
		System.out.println("Digite o terceiro número: ");
		c = entrada.nextInt();
		
		int menor, meio, maior;
		
		if (a <= b && a <= c) {
			menor = a;
		if (b <= c) {
			meio = b;
			maior = c;
		} else {
			meio = c;
			maior = b;
			
		}else if (b <= a && b <= c ) {
			menor = b;
			if (a <=c) {
				meio = a;
				maior = c;
			} else {
				meio = c;
				maior = a;
				
			}
		} else {
			menor = c;
			if(a <= b) {
				meio = a;
				maior = b;
			}else {
				meio = b;
				maior = a;
			}
			
		}
		
		System.out.println("Ordem crescente: " + menor + "," + meio + "," + maior);
		
		entrada.close();
		
		}
		

	


