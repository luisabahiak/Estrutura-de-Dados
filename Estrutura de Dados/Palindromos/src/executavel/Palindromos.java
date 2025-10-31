package executavel;

import java.util.Scanner;

public class Palindromos {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String entrada;
		boolean chave = true;
		
		entrada = sc.nextLine();
		String[] palavra = entrada.split("");
		int tam = palavra.length;
		
		for(int i = 0; i<tam; i++) {
			 if(palavra[i].equals(palavra[tam-1-i])){
				 chave = true;
			 }
			 else {
				 chave = false;
				 break;
			 }
		}
		
		if(chave) {
			System.out.println("Sim");
		}
		else {
			System.out.println("Nao");
		}
		
		}

}
