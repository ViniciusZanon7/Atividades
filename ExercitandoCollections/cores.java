package ExercitandoCollections;

import java.util.HashSet;
import java.util.Set;

public class cores {

    public static void main(String[] args) {
    
    Set<String> cores = new HashSet<>();
    cores.add("Vermelho");
    cores.add("Azul");
    cores.add("Verde");
    cores.add("Amarelo");
    cores.add("Verde"); //Testar se realmente o "HashSet" não aceita duplicatas

    for (String cor : cores) {
        System.out.println(cor);
    }
}
}