//criando a class SimplesMap do zero

package executavel;

import java.util.ArrayList;
import java.util.List;

class Node<K, V> {
    K chave;
    V valor;
    Node<K, V> next; // referência para o próximo nó

    Node(K chave, V valor) {
        this.chave = chave;
        this.valor = valor;
        this.next = null; // o next nó comeca nulo
    }
}

class SimplesMap<K, V> {
    private Node<K, V> head; // referência para o primeiro nó

    public SimplesMap() {
    	head = null; // inicia a lista vazia
    }

    // OPERACAO DE INSERCAO: metodo para adicionar um par chave-valor
    public void add(K chave, V valor) {
        if (head == null) {
            // se a lista estiver vazia, criamos o primeiro nó
        	head = new Node<>(chave, valor);//atribuimos o valor e a chave inseridas ao primeiro nó
            return;
        }

        Node<K, V> atual = head; //inicializa variavel atual para iterar a lista
        while (atual != null) { //enquanto houver nós na lista ela vai seguir
            if (atual.chave.equals(chave)) {
                atual.valor = valor; // atualiza o valor se a chave já existir
                return;
            }
            if (atual.next == null) { //se o proximo no for nulo, é o final da lista e da break
                break; 
            }
            atual = atual.next;
        }
        // caso nao tenha sido encontrado a chave, adiciona um novo nó ao final da lista
        atual.next = new Node<>(chave, valor);
    }

    // OPERACAO DE BUSCAR: obtém o valor associado a uma chave (entrada)
    public V get(K chave) {
        Node<K, V> atual = head;//inicia uma variavel que comeca no primeiro nó	
        while (atual != null) { //enquanto houver nó na lista o loop segue
            if (atual.chave.equals(chave)) { // compara se a chave é igual a que estamos buscando
                return atual.valor; // caso seja, retorna o valor da chave
            }
            atual = atual.next; // caso nao seja, move para o próximo nó
        }
        return null; // retorna null se a chave não for encontrada
    }

    // OPERACAO DE REMOCAO: remove um par chave-valor
    public void remove(K chave) {
        if (head == null) return; // se a lista estiver vazia, não faz nada

        // se o nó a ser removido é o primeiro
        if (head.chave.equals(chave)) {//compara se a chave é igual a chave que precisa ser removida
        	head = head.next; // se sim, move o head para o próximo nó, removendo o primeiro nó da lista
            return;
        }

        Node<K, V> atual = head; //inicia a varial atual para iterar a lista
        while (atual.next != null) { //enquanto o proximo nó existir, ele vai seguir o loop
            if (atual.next.chave.equals(chave)) { //compara se a chave é igual a chave que precisa ser removida
                atual.next = atual.next.next; // se sim, remove o nó,  movendo o head para o próximo nó,
                return;
            }
            atual = atual.next; //caso nao, move para o próximo nó
        }
    }

    //OPERACAO VERIFICAR EXISTENCIA: Verifica se uma chave existe
    public boolean containsKey(K chave) {
        Node<K, V> atual = head; //cria nó para percorrer a lista
        while (atual != null) {
            if (atual.chave.equals(chave)) {
                return true; // retorna true se a chave for encontrada
            }
            atual = atual.next; // move para o próximo nó, caso nao seja a chave
        }
        return false; // retorna false se a chave não for encontrada
    }
    
    //OPERACAO PARA LISTAR: lista os elementos do map
    public void print() {
        Node<K, V> atual = head; // começa do primeiro nó
        
        if (atual == null) {//verifica se a lista está vazia
            System.out.println("O mapa está vazio.");
            return; // se a lista estiver vazia, imprime mensagem e retorna
        }

        System.out.println("Elementos do mapa:"); 
        while (atual != null) { //enquanto o atual nao for nulo, printa os elementos do mapa
            System.out.println("Chave: " + atual.chave + ", Valor: " + atual.valor); // Imprime chave e valor
            atual = atual.next; // Move para o próximo nó
        }
    }
}

public class Main {

	public static void main(String[] args) {
		
		SimplesMap<Integer, String> mapa = new SimplesMap<>();

		// adicionando elementos
        mapa.add(1 , "Maria");
        mapa.add(2, "Luisa");
        mapa.add(3, "Babi");

        // acessando um valor
        System.out.println("Nome associado à chave número '1': " + mapa.get(1));

        // verificando se uma chave existe
        if (mapa.containsKey(2)) {
            System.out.println("A chave '2' existe no mapa.");
        }
        System.out.println();
        
        //lista os elementos do mapa
        mapa.print();
        System.out.println();
        
        // removendo um elemento
        mapa.remove(3);
        System.out.println("Após remover '3', valor associado à chave '3': " + mapa.get(3));
        System.out.println();
        System.out.println("Lista atualizada...");
        mapa.print();
    }
	
}
