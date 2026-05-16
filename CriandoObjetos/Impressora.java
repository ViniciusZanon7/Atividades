package CriandoObjetos;

import CriandoObjetos.molde.Produto;

public class Impressora {

    public void imprimirNota(Produto produto) {
        System.out.println("[NOTA FISCAL]");
        produto.exibirDetalhes();
    }
    
}
