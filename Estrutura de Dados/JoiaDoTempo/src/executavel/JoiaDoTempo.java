package executavel;

import java.util.Scanner;

public class JoiaDoTempo {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	String entrada, HF, HA, HDF;
	boolean chave = false;
	
	while(true) {
		entrada = sc.nextLine();
		String[] respostas = entrada.split(" ");
		HF = respostas[0];
		HDF = respostas[1];
		HA = respostas[2];
		
		if((HF.equals("FIM")) && HDF.equals("FIM") && HA.equals("FIM")){
			break;
		}
		
		if ((respostas[0].equals("NAO")) && (respostas[1].equals("SIM")) && (respostas[2].equals("NAO"))) {
			chave = true;
		}
	
	}
	
	if(chave) {
		System.out.println("VITORIA");
	}
	else {
		System.out.println("DERROTA");
	}
		
	}

}
