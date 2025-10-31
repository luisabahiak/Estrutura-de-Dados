package executavel;

import java.util.Scanner;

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
		
		
		//8)Retorna o último elemento da lista sem removê-lo. Se a lista estiver vazia, retorna null
		public T returnLast() {
		if(isEmpty()) {return null;}
			
			T data = tail.data;
			return data;
		}
		
		public T returnFirst() {
			if(isEmpty()) { //verifica se esta vazia
				return null; //retorna nulo se estiver
			}
			return head.data; //retorna o dado do primeiro no (primeiro elemento)
		}
		
		public T returnLastRemove() {
		    if (isEmpty()) { // verifica se está vazia
		        return null; // retorna nulo se estiver
		    }
		    
		    T data = tail.data; // armazena o dado do último nó (último elemento)
		    
		    // Atualiza o ponteiro tail para o nó anterior
		    tail = tail.prev;
		    
		    // Se a lista não ficar vazia, atualiza o ponteiro next do novo tail
		    if (tail != null) {
		        tail.next = null;
		    } else { // Se a lista ficar vazia, atualiza o head para null
		        head = null;
		    }
		    
		    size--; // diminui o tamanho da lista
		    return data; // retorna o dado do último nó
		}
		public T returnFirstRemove() {
		    if (isEmpty()) { // verifica se está vazia
		        return null; // retorna nulo se estiver
		    }
		    
		    T data = head.data; // armazena o dado do primeiro nó (primeiro elemento)
		    
		    // Atualiza o ponteiro head para o próximo nó
		    head = head.next;
		    
		    // Se a lista não ficar vazia, atualiza o ponteiro prev do novo head
		    if (head != null) {
		        head.prev = null;
		    } else { // Se a lista ficar vazia, atualiza o tail para null
		        tail = null;
		    }
		    
		    size--; // diminui o tamanho da lista
		    return data; // retorna o dado do primeiro nó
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
	
	DoublyLinkedList <Integer> listaEsquerda = new DoublyLinkedList<>();	
	DoublyLinkedList <Integer> listaDireita = new DoublyLinkedList<>();
	
	
	int L1, L2, primeiroE, primeiroD;
	
	Scanner sc = new Scanner(System.in);
	
	primeiroE = sc.nextInt();
	primeiroD= sc.nextInt();
	listaEsquerda.insertAtBeginning(primeiroE);
	listaDireita.insertAtBeginning(primeiroD);
	
	for(int i = 0; i<27; i++) {
		L1 = sc.nextInt();
		L2 = sc.nextInt();
		
		if(L1 == listaEsquerda.returnLast()) {
			listaEsquerda.insertAtEnd(L1);
			listaEsquerda.insertAtEnd(L2);
		}
		else if(L2 == listaEsquerda.returnLast()) {
			listaEsquerda.insertAtEnd(L2);
			listaEsquerda.insertAtEnd(L1);
		}
		else if(L1 == listaDireita.returnLast()) {
			listaDireita.insertAtEnd(L1);
			listaDireita.insertAtEnd(L2);
		}
		else if(L2 == listaDireita.returnLast()) {
			listaDireita.insertAtEnd(L2);
			listaDireita.insertAtEnd(L1);
		}
	}
	
		
	while( !listaEsquerda.isEmpty() && listaEsquerda.size()>1) {
		System.out.println(listaEsquerda.returnLastRemove()+ " " + listaEsquerda.returnLastRemove());
	}
	
	System.out.println(primeiroE + " " + primeiroD);
	
	listaDireita.returnFirstRemove();
	
	while( !listaDireita.isEmpty()&& listaDireita.size()>1) {
		System.out.println(listaDireita.returnFirstRemove()+ " " + listaDireita.returnFirstRemove());
	}
	
	}
	
	
}
