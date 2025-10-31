package executavel;

import java.util.Scanner;

public class BarrasDeOuro {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num, total = 0;
		
		do 
		{
			num = sc.nextInt();
			total += num;
		}while(num!=0);
		
		System.out.println(total);
	}

}
