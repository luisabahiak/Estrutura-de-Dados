package executavel;

import java.util.Scanner;

class PilhaEncadeada <T>  {
	private No <T> topo; 
	
	// Construtor da pilha
    public PilhaEncadeada() {
        this.topo = null; 
    }
    
    // verifica se a pilha está vazia 
    public boolean isVazia(){
    	 return this.topo == null; 
    } 
    
    // retorna a quantidade de elementos armazenados na pilha
    public int getQuantidade(){ 
    	int qtde = 0; 
    	No<T> atual = this.topo; 
    	while (atual != null){ 
    		++qtde; 
    		atual = atual.getProximo(); 
    	} 
    	return qtde; 
    } 
    
    // empilhar
    public void push(T elemento) {
        No<T> novoNo = new No<>(elemento);
        novoNo.setProximo(topo); 
        topo = novoNo; // O novo nó se torna o topo da pilha
    }
    
    // Retorna o elemento do topo sem removê-lo
    public T peek() {
        if (isVazia()) {
            return null; 
        }
        return topo.getElemento(); 
    }

    // Desempilha um elemento da pilha
    public T pop() {
        if (isVazia()) {
            return null; 
        }
        T elemento = topo.getElemento(); 
        topo = topo.getProximo(); 
        return elemento;
    }

}

class No <T> {
	private T elemento; 
	private No<T> proximo; 
	
	// Construtor
    public No(T elemento) {
        this.elemento = elemento;
        this.proximo = null;
    }
	

    public T getElemento() {
        return elemento;
    }

    public void setElemento(T elemento) {
        this.elemento = elemento;
    }

    public No<T> getProximo() {
        return proximo;
    }

    public void setProximo(No<T> proximo) {
        this.proximo = proximo;
    }
}
public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		sc.nextLine();
		
		for(int i = 0; i<n; i++) {
			boolean chave = true;
			PilhaEncadeada<String> pilha = new PilhaEncadeada<>();
			String linha = sc.nextLine().trim();
			
			 for (char c : linha.toCharArray()) {
	            String a = String.valueOf(c); 
	            
				if(a.equals("(") || a.equals("{") || a.equals("[") || a.equals("<")) {
					pilha.push(a);
				}
				else {
					if((a.equals(")") && (pilha.isVazia() || !pilha.peek().equals("("))) ||
	                   (a.equals("]") && (pilha.isVazia() || !pilha.peek().equals("["))) ||
	                   (a.equals("}") && (pilha.isVazia() || !pilha.peek().equals("{"))) ||
	                   (a.equals(">") && (pilha.isVazia() || !pilha.peek().equals("<")))){
						chave = false;
						break;
					}
					else {
						pilha.pop();
					}
				}
			}
			 
			if (chave && pilha.isVazia()) {
	                System.out.println("Y");
	            } else {
	                System.out.println("N");
	            }
		}
		  sc.close();

	}

}
