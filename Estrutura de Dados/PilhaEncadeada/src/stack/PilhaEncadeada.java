package stack;

public class PilhaEncadeada <T>  {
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
    
    public void imprime() {
    	if (!isVazia()) {
    		No<T> atual = this.topo;
    		while(atual!=null) {
    			System.out.println(atual.getElemento());
    			atual = atual.getProximo();
    			}
    		}
    	else {
    		System.out.println("Pilha vazia.");
    	}
    }
    
    public boolean thereIs(T el) {
    	No<T> atual = this.topo;
    	while(atual!=null) {
    		if(atual.getElemento()==el) {
    			return true;
    		}
    		else {atual = atual.getProximo();}
    		
    	}
    	return false;
    }
    
    public void esvaziar() {
        topo = null; // Redefine o topo para null, esvaziando a pilha
    }
}