package executavel;

import java.util.Scanner;

class LinkedList<T> {
	private Node<T> head; // Referência/Ponteiro para o primeiro nó
	private int size; // Tamanho da lista

	public LinkedList() {
		this.head = null; // Inicia a lista vazia apontando para null
		this.size = 0;
	}
	
	// 1) Verifica se a lista está vazia
	public boolean isEmpty() {
		return size == 0;
	}
	

	// Adiciona um novo nó no início da lista
	public void addFirst(T data) {
		Node<T> newNode = new Node<>(data);

		newNode.next = head;
		head = newNode;
		size++;

	}

	// Adiciona um novo nó ao final da lista
	public void addLast(T data) {
		Node<T> newNode = new Node<>(data);
		if (isEmpty()) {
			head = newNode;
		} else {
			Node<T> current = head;
			while (current.next != null) {
				current = current.next;
			}
			current.next = newNode;
		}
		size++;
	}

	
	// 6) retorna o primeiro elemento repetido da lista
	public T repeatedElement() {
		Node<T> current = head;//inicializa no comeco da lista
		
		while(current != null) { //percorre a lista
			Node<T> aux = current.next; //cria um aux para percorrer a partir do proximo da lista
			while(aux != null) {
				if(current.data.equals(aux.data)) { //compara o dado anterior com o seguinte
					return current.data; //retorna o primeiro elemento repetido
				}
				aux = aux.next; //passa para o proximo nó
			}
			current = current.next;//move para o proximo nó
		}
		return null; //se nao houver elementos repetidos retorna nulo
	}
	
}

class Node<T> { //nó da lista
	T data;
	Node<T> next;

	public Node(T data) {
		this.data = data;
		this.next = null;
	}

}

class Main {

	public static void main(String[] args) {
		
		LinkedList <Integer> lista = new LinkedList<>();
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		for(int i = 0; i<n; i++) {
			lista.addLast(sc.nextInt());
		}
		
		if(lista.repeatedElement()==null) {
			System.out.println(-1);
			
		}
		else {
			System.out.println(lista.repeatedElement());
		}
		
	}

}