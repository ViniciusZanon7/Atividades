package CriandoObjetos;

import java.util.ArrayList;

import CriandoObjetos.molde.Eletronico;
import CriandoObjetos.molde.Livro;
import CriandoObjetos.molde.Produto;

public class Aplicacao {

    public static void main(String[] args) {
        Produto produto1 = new Produto ("Notebook", 3500.00);
        Produto produto2 = new Produto("Mouse", 150.00);
        Livro livro1 = new Livro("Java iniciante", 59.90, "John Doe");
        Eletronico eletronico1 = new Eletronico("Smartphone", 1500.00, 
        12);

        Impressora impressora = new Impressora();

        livro1.aplicarDesconto(10);

        impressora.imprimirNota(produto1);
        impressora.imprimirNota(livro1);
        impressora.imprimirNota(eletronico1);
        
        ArrayList<Produto> listaProdutos = new ArrayList<>();
        listaProdutos.add(produto1);
        listaProdutos.add(produto2);
        listaProdutos.add(livro1);
        listaProdutos.add(eletronico1);

        for (Produto produto : listaProdutos) {
            System.out.println("Conheça nossos produtos:" + produto.getNome() +
            " por R$ " + produto.getPreco());
        }
        }
        
    }
