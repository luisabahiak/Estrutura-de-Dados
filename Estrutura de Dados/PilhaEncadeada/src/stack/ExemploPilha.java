package stack;

public class ExemploPilha {

	public static void main(String[] args) {
				
		// pilha encadeada
		PilhaEncadeada<Integer> pilha2 = new PilhaEncadeada<>();
		pilha2.push(4);
        pilha2.push(8);
        pilha2.push(6);
		pilha2.push(5);
		pilha2.push(4);
		pilha2.push(3);
		pilha2.push(2);
        System.out.println(pilha2.peek());
        System.out.println(pilha2.getQuantidade()); 
		System.out.println(pilha2.pop()); 
		System.out.println(pilha2.peek());
		pilha2.imprime();
		//pilha2.esvaziar();
		pilha2.imprime();
		System.out.println(pilha2.thereIs(10));
		System.out.println(pilha2.thereIs(4));
		
	}

}