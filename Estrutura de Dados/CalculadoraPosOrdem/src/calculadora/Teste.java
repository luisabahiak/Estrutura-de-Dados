package calculadora;

import java.util.Scanner;

public class Teste {
    public static void main(String[] args) {
    	
    	Scanner sc = new Scanner(System.in);
    	String expressao = sc.nextLine();
    	
        try {
            double resultado = CalculadoraPosOrdem.calcularExpressao(expressao);
            System.out.println("Resultado: " + resultado);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}