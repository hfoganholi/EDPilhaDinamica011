package controller;

import com.github.hfoganholi.controller.PilhasDinamicasIntController;

public class OperaContaPilhaController {
	
	public int OperaContaPilha (int[] vetor) {
		PilhasDinamicasIntController pilha = new PilhasDinamicasIntController();
		int saida = 0;
		try {
			// a. O vetor deve ser percorrido do primeiro ao último elemento
			for (int valor : vetor) {
			
				// b. Caso seja um número positivo ou 0, fazer o push do valor
				if (valor >= 0) {
					pilha.push(valor);
				} 
				// c. Caso seja um número negativo...
				else {
					// Fazer o pop de 2 valores
					int val1 = pilha.pop();
					int val2 = pilha.pop();
				
					// Somá-los
					int soma = val1 + val2;
				
					// Fazer o push do número negativo
					pilha.push(valor);
				
					// E o push do resultado da soma
					pilha.push(soma);
				}
			}
		
			// d. Ao término do vetor, apresentar a quantidade de valores presentes na pilha
			saida = pilha.size();
		
		} catch (Exception e) {
			System.err.println("Erro ao manipular a pilha: " + e.getMessage());
		}
		return saida;
	}
}
