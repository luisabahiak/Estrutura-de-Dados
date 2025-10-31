package executavel;

import java.util.Scanner;

public class ContabilizandoPokemons {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String entrada1, entrada2;
		
		entrada1 = sc.nextLine();
		entrada2 = sc.nextLine();
		//Integer.parseInt(entrada1);
		
		String[] pok1 = entrada1.split(" ");
		String[] pok2 = entrada2.split(" ");
		int K = Integer.parseInt(pok1[0]);
		int J = Integer.parseInt(pok1[1]);
		int H = Integer.parseInt(pok1[2]);
		int K1 = Integer.parseInt(pok2[0]);
		int J1 = Integer.parseInt(pok2[1]);
		int H1 = Integer.parseInt(pok2[2]);
		
		K = K + K1;
		J = J + J1;
		H = H + H1;
		
		System.out.println(K + " " + J + " " + H);
	}

}
