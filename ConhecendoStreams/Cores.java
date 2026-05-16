package ConhecendoStreams;

import java.util.ArrayList;
import java.util.List;

public class Cores {

    public static void main(String[] args) {

        List<String> cores = new ArrayList<>();
        cores.add("Vermelho");
        cores.add("Azul");
        cores.add("Verde");
        cores.add("Amarelo");
        cores.add("Ciano");
        cores.add("Preto");
        cores.add("Branco");

        List<String> coresComV = cores.stream()
        .filter(cor -> cor.startsWith("V"))
        .toList();

        System.out.println(coresComV);



    }
    
}
