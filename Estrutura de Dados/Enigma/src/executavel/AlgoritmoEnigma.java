package executavel;

import java.util.Scanner;

public class AlgoritmoEnigma {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N, cont = 0;
		String dados, palavra;
		
		N = sc.nextInt();
		dados = sc.nextLine();
		String[] vetD = dados.split("");
		palavra = sc.next(); 
		String[] vetP = palavra.split("");
		
			for(int k = 0; k<vetD.length; k++) {
				
				if(vetP[0].equals(vetD[k])) {
					cont++;
					for(int l = 1; l < vetP.length; l++)
					{
						if (vetP[l].equals(vetD[k+l])){
							cont++;	
							if(cont >= vetP.length+1){break;}
						}
						else {break;}
					}
				
				}
				if(cont >= vetP.length+1){break;}
			}
	
		if (cont == vetP.length+1) {
			System.out.println("Palavra chave encontrada");
		}
		else {
			System.out.println("Nenhuma informacao util");
		}
	}

}
