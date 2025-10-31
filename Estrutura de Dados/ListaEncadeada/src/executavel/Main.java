package executavel;


/* ----Luísa Bahia Katsivalis-----
*/
class LinkedList<T> {
	private Node<T> head; // Referência/Ponteiro para o primeiro nó
	private int size; // Tamanho da lista

	public LinkedList() {
		this.head = null; // Inicia a lista vazia apontando para null
		this.size = 0;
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

	// Remove o primeiro elemento da lista
	public T removeFirst() {
		if (isEmpty()) { // False
			throw new IllegalStateException("A lista está vazia.");
		}
		T data = head.data;
		head = head.next;
		size--;
		return data;
	}

	// Remove o último elemento da lista
	public T removeLast() {

		if (head == null) { // Lista vazia
			throw new IllegalStateException();
		}
		T data;
		
		// Lista com apenas 1 no
		if (head.next == null) {
			data = head.data;
			head = null;
		}else {		
			Node<T> current = head;
			
			while (current.next != null && current.next.next != null) { 
				current = current.next;
			}
			data = current.next.data;
			current.next = null;
		}
		size--;
		return data;
	}

	// 2) Obtém o tamanho da lista
	public int size() {
		return size;
	}

	
	// 1) Verifica se a lista está vazia
	public boolean isEmpty() {
		return size == 0;
	}
	
	// 3) verifica se um elemento esta presente a lista
	public boolean present(T data) {
		Node<T> current = head; //comecando no primeiro nó
		
		while(current != null) { //percorre a lista
			if(current.data.equals(data)) { //compara o dado com o dado da lista
				return true; //retorna verdadeiro se forem iguais
			}
			current = current.next; //move para o proximo nó		
		}
		
		return false; //caso tenha percorrido tudo e nao retornado true, retorna false
	}
	
	// 4) retorna o primeiro elemento da lista
	public T returnFirst() {
		if(isEmpty()) { //verifica se esta vazia
			return null; //retorna nulo se estiver
		}
		return head.data; //retorna o dado do primeiro no (primeiro elemento)
	}
	
	// 5) retorna o primeiro elemento da lista
	public T returnLast() {
		if(isEmpty()) { //verifica se esta vazia
			return null; //retorna nulo se estiver
		}
		
		Node<T> current = head; //comecando do primeiro no
		while(current.next != null) { //percorre a lista ate o next for nulo
			current = current.next; //vai para o proximo no se nao for o ultimo
		}
		return current.data; //quando next for nulo retorna a dado do ultimo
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
	
	// Imprime a lista
	public void print() {
		if (!isEmpty()) { 
			Node<T> current = head;
			while (current != null) { // True
				System.out.println(current.data);
				current = current.next;
			}
		}
	}
	
	public void addAt(int index, T data) {
	    // Verifica se o índice é válido (de 1 até size + 1)
	    if (index >= 1 && index <= size + 1) {

	        Node<T> newNode = new Node<>(data);

	        // Se o índice for 1, insere no início da lista
	        if (index == 1) {
	            newNode.next = head;
	            head = newNode;
	        } else {
	            Node<T> current = head;
	            // Vai até o nó anterior à posição desejada
	            for (int i = 1; i < index - 1; i++) {
	                current = current.next;
	            }
	            newNode.next = current.next; // Faz o novo nó apontar para o próximo nó
	            current.next = newNode; // O nó anterior aponta para o novo nó
	        }

	        size++; // Incrementa o tamanho após a inserção
	    }
	}
	
	public T removeAt(int index) {
	    if (index < 1 || index > size) {
	        throw new IndexOutOfBoundsException();
	    }

	    T data;

	    if (index == 1) { //  primeiro nó
	        data = head.data;
	        head = head.next;
	    } else {
	        Node<T> current = head;

	        for (int i = 1; i < index - 1; i++) { 
	            current = current.next;
	        }

	        data = current.next.data;
	        current.next = current.next.next; // Nó anterior apontar para o nó após o removido
	    }

	    size--; 
	    return data;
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
		
		LinkedList <String> lista = new LinkedList<>();
		
		lista.addFirst("Hermione");
		lista.addFirst("Elsa");
		
		lista.addLast("Harry Potter");
		lista.addLast("Darth Vader");
		
		lista.addAt(3, "Mario");
		lista.print();
		lista.removeAt(2);

		
		System.out.println("---------");
		
		lista.removeFirst();
		lista.removeLast();
		
		lista.print();
		
		//tamanho
		System.out.println("Tamanho da lista: " + lista.size());
	
		//vazio
		if(lista.isEmpty()) {
			System.out.println("A lista está vazia.");
		}
		else {
			System.out.println("A lista contém elementos.");
		}
		
		
		//verifica se "Mario" está na lista
	    if (lista.present("Mario")) {
	        System.out.println("Mario está na lista.");
	    } else {
	        System.out.println("Mario não está na lista.");
	    }
		

		//retorna o primeira elemento
		System.out.println(lista.returnFirst());
		
		//retorna ultimo elemento
		System.out.println(lista.returnLast());
		
		//retorna primeiro elemento repetido
		lista.addLast("Harry Potter");
		System.out.println(lista.repeatedElement());
	
	}

}