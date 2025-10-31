/* ----Luísa Bahia Katsivalis-----
*/

package executavel;

class DoublyLinkedList<T extends Comparable<T>> {

	   private Node<T> head;
	   private Node<T> tail;
	   private int size;

	   // Construtor
	   public DoublyLinkedList() {
	       this.head = null;
	       this.tail = null;
	       this.size = 0;
	   }
	   
	   // Inserir nó no final da lista
	   public void insertAtEnd(T data) {
	       Node<T> newNode = new Node<>(data);
	       if (head == null) {
	           head = newNode;
	           tail = newNode;
	       } else {
	           tail.next = newNode;
	           newNode.prev = tail;
	           tail = newNode;
	       }
	       size++;
	}
	   
	   // Inserir nó no início da lista
	   public void insertAtBeginning(T data) {
	       Node<T> newNode = new Node<>(data);
	       if (head == null) {
	           head = newNode;
	           tail = newNode;
	       } else {
	           newNode.next = head;
	           head.prev = newNode;
	           head = newNode;
	       }
	       size++;
	   }
	   
	   public void deleteNode(T data) {
	       Node<T> current = head;
		// Busca pelo nó a ser removido
	       while (current != null && !current.data.equals(data)) {
	           current = current.next;
	       }
	       if (current == null) {
	           System.out.println("Nó não encontrado.");
	           return;
	       }
	       if (current == head) { // Caso o nó seja a cabeça
	           head = head.next;
	           if (head != null) {
	               head.prev = null;
	           }
	       }
	       else if (current == tail) { // Caso o nó seja a cauda
	           tail = tail.prev;
	           tail.next = null;
	       }
	       else {
	           current.prev.next = current.next;
	           current.next.prev = current.prev;
	       }
	       size--;  
	   }
	   
	   public void insertInOrder(T data) {
	       Node<T> newNode = new Node<>(data);
	       if (head == null) {  // Caso a lista esteja vazia
	           head = newNode;
	           tail = newNode;
	       }
	       else if (newNode.data.compareTo(head.data) <= 0) { // inserir no início
	           newNode.next = head;
	           head.prev = newNode;
	           head = newNode;
	       }
	       else if (newNode.data.compareTo(tail.data) >= 0) {  // inserir no fim
	           tail.next = newNode;
	           newNode.prev = tail;
	           tail = newNode;
	       }
	       else {						// Inserção no meio 
	           Node<T> current = head;
	           while (current != null && current.data.compareTo(newNode.data) < 0) {
	               current = current.next;
	           }

	           newNode.prev = current.prev;
	           newNode.next = current;
	           current.prev.next = newNode;
	           current.prev = newNode;
	       }
	       size++; 
	   }
	   
		// 1) Verificar se a lista está vazia. Retorna true se não houver elementos e false caso contrário.

		public boolean isEmpty() {
			if( size == 0) {
				return true;
			}
			return false;
		}
		
		// 2) Retornar a quantidade de elementos na lista.
		public int size() {
			return size;
		}
		
		//3) Verificar se um elemento está presente na lista. Retorna true se encontrar o elemento e false caso contrário.
		public boolean isPresent(T data) {
			Node<T> current = head; //comeca no primeiro nó
			while(current != null) { //percorre a lista
				if(current.data.equals(data)) { //compara o dado com o dado da lista
					return true; //retorna verdadeiro se forem iguais
				}
				current = current.next; //move para o proximo nó		
			}
			
			return false; //caso tenha percorrido tudo e nao retornado true, retorna false
			
		}
	   
	// 4)Imprimir os elementos da lista a partir do último elemento.
		public void printFromTheEnd() {
			if (!isEmpty()) { 
				Node<T> current = tail; //inicia o nó pelo final
				while (current != null) { //enquanto o nó nao for nulo
					System.out.println(current.data);//printa o dado
					current = current.prev;//aponta para o nó anterior
				}
			}
		}
		
		//5)Remover o primeiro elemento da lista e retornar os dados. Se a lista estiver vazia, retorna null
		public T deleteFirst() {
			
			if(isEmpty()) {			
				return null;
			}
			
			T data = head.data;
			head = head.next;//transforma a head no proximo dado
			head.prev = null;//tira o anterior head
			size--;//diminui o tamanho
			return data;//retorna os dados
			
		}
		
		//6)Remover o último elemento da lista e retornar os dados. Se a lista estiver vazia, retorna null 
		public T deleteLast() {
			
			if(isEmpty()) {			
				return null;
			}
			
			T data = tail.data;
			tail = tail.prev;//transforma o tail no dado anterior
		    tail.next = null;//tira o ultimo tail
		    size--;//diminui o tamanho
		    return data;
		}
		
		//7)Retornar o primeiro elemento da lista sem removê-lo. Se a lista estiver vazia, retorna null
		public T returnFirst() {
			
			if(isEmpty()) {return null;}
			
			T data = head.data;
			return data;
		}
		
		//8)Retorna o último elemento da lista sem removê-lo. Se a lista estiver vazia, retorna null
		public T returnLast() {
		if(isEmpty()) {return null;}
			
			T data = tail.data;
			return data;
		}
		
		//9)Retornar o primeiro elemento repetido encontrado na lista. Se não houver elementos repetidos, retorna null.
		public T repeatedElement() {
			Node<T> current= head;//comeca pelo primeiro nó
			while(current.next!=null) {
				Node<T> aux = head.next;//cria auxiliar para percorrer enquanto compara cada dado
				while(aux.next!=null) {
					if(current.data.equals(aux.data)) {
						return current.data; 
					}
					aux = aux.next;
					}
				current = current.next;
			}
			return null;
		}
}

class Node<T> {

	T data;
	Node<T> prev;
	Node<T> next;
	
	public Node(T data) {
	    this.data = data;
	    this.prev = null;
	    this.next = null;
	}
}

public class Main {
	public static void main(String[] args) {
	
	DoublyLinkedList <String> lista2 = new DoublyLinkedList<>();
	
	lista2.insertAtBeginning("5");
	lista2.insertAtEnd("8");
	lista2.insertAtEnd  ("10");
	lista2.insertAtBeginning("2");

	lista2.insertInOrder("3");
	lista2.deleteNode  ("5"); 
	lista2.deleteNode("2");
	
	/*lista2.insertInOrder("10");
	lista2.insertInOrder("3");
	
	
	/*lista2.deleteFirst();
	lista2.deleteLast();
	
	System.out.println(lista2.returnFirst());
	System.out.println(lista2.returnLast());
	System.out.println();*/
	
	lista2.printFromTheEnd();
	lista2.repeatedElement();
	
	}
	
	
}
