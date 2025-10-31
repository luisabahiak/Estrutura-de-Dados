package executavel;

import stack.PilhaEstatica;

public class ExemploPilha {
	public static void main(String[] args) {
				
		PilhaEstatica<Integer> pilha = new PilhaEstatica<>(5);
		pilha.push(6);
		pilha.push(5);
		pilha.push(4);
		pilha.push(3);
		pilha.push(2);	
		System.out.println(pilha.peek());
		System.out.println(pilha.getQuantidade());
		System.out.println(pilha.pop());
		System.out.println(pilha.peek());
		pilha.push(1);
		pilha.imprimir();
		System.out.println(pilha.isThere(8));
		System.out.println(pilha.isThere(5));
		pilha.esvaziar();
		pilha.imprimir();
	}
}