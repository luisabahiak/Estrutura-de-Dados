package executavel;

import java.util.Scanner;

class PilhaEstatica <T>{
	private T[] elementos;
	private int topo;
	private int tamanho;
	
	// Construtor da pilha
	@SuppressWarnings("unchecked")
	public PilhaEstatica(int tamanho) {
		this.elementos = (T[]) new Object[tamanho];
		this.tamanho = tamanho;
		this.topo = -1; 	// pilha vazia
	}
	
	// verifica se a pilha está vazia
		boolean isVazia(){
			return (this.topo == -1);
		}
		
		// verifica se a pilha está cheia
		boolean isCheia(){
			return (this.topo+1 == this.tamanho);
		}
		
		// retorna a quantidade de elementos armazenados na pilha
		int getQuantidade(){
		  return this.topo + 1;
		}
		
		// Empilhando um elemento na pilha
		   public boolean push(T elemento) {
		       if (isCheia()) {
		           return false; // pilha cheia
		       }
		       elementos[++this.topo] = elemento;
		      
		       return true;
		   }
		   
		// Retornar o elemento do topo sem removê-lo
		   public T peek() {
		       if (isVazia()) {
		           return null;
		       }
		       return elementos[this.topo];
		   }
		   // Desempilha um elemento da pilha
			public T pop(){
				if (this.isVazia())
					 return null;
				
				return this.elementos[this.topo--];
			}




}

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		PilhaEstatica<Integer> pilha = new PilhaEstatica<>(n);
		
		for(int i = 0; i<n; i++) {
			int a = sc.nextInt();
			if (a == -1) {
                // Se o componente for -1, remove o último componente útil, se existir
                if (!pilha.isVazia()) {
                    pilha.pop();
                }
			}
			else {
				pilha.push(a);
			}
		}
		
		int count = 0;
		while(!pilha.isVazia()) {
			count+=pilha.pop();
		}
		
		System.out.println(count);
		 sc.close();
	}

}
