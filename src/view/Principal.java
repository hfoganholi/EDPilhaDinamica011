package view;

import controller.OperaContaPilhaController;

public class Principal {

	public static void main(String[] args) {
		OperaContaPilhaController ctrl = new OperaContaPilhaController();
		int[] vetor = {0, 5, 7, -4, 3, 5, -2, -1, 10, 4, 3, -6, 2, -9, 1, -5};
		int resultado = ctrl.OperaContaPilha(vetor);
		System.out.println("A quantidade de valores do vetor: " + resultado);
	}
}
