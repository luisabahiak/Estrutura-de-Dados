package executavel;

import java.util.Scanner;

public class TabuadaZezinho {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N;
		
		N = sc.nextInt();
		
		for (int i = 0; i<101; i++) 
		{
			System.out.println(i * N);
		}
		
	}

}
