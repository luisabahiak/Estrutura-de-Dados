package executavel;

//usando a classe HashMap do Java
import java.util.HashMap; //importando a classe HashMap
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // criando um HashMap
        Map<Integer, String> mapa = new HashMap<>(); 

        // adicionando elementos, usando o metodo put()
        mapa.put(1, "Maria");
        mapa.put(2, "Luisa");
        mapa.put(3, "Babi");

        // acessando um valor usando o metodo get()
        System.out.println("Valor associado à chave '2': " + mapa.get(2));
        System.out.println();
        
        // verificando se uma chave existe, usando metodo containsKey
        if (mapa.containsKey(1)) {
            System.out.println("A chave '1' existe no mapa.");
        }
        System.out.println();

        // removendo um elemento usando método remove()
        mapa.remove(3);
        System.out.println("Após remover '3': " + mapa);
        System.out.println();

        // iterando sobre as entradas do mapa
        System.out.println("Elementos do mapa:");
        for (Map.Entry<Integer, String> entrada : mapa.entrySet()) {
            System.out.println("Chave: " + entrada.getKey() + ", Valor: " + entrada.getValue());
        }
    }
}

