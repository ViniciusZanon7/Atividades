package ExercitandoCollections;

import java.util.HashMap;
import java.util.Map;

public class EstoqueLoja {

    public static void main(String[] args) {

    Map<Integer, String> estoque = new HashMap<>();

    estoque.put(10021, "Teclado");
    estoque.put(10022, "Mouse");
    estoque.put(10023, "Monitor");
    estoque.put(10024, "Impressora");
    estoque.put(10022, "CPU"); //Testar se realmente o "HashMap" aceita chaves duplicadas

    System.out.println(estoque.get(10022));

    for (Integer codigo : estoque.keySet()) {
        System.out.println("Codigo: " + codigo + " - Produto: " + estoque.get(codigo));
    }

    
}
}
