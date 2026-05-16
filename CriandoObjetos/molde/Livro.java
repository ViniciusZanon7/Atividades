package CriandoObjetos.molde;

import CriandoObjetos.Promocional;

public class Livro extends Produto implements Promocional {

    private String autor;

    public Livro(String nome, double preco, String autor) {
        super(nome, preco);
        this.autor = autor;
    }

    @Override
    public void aplicarDesconto(double porcentagem) {
        double precoAtual = getPreco();
        double valorDesconto = precoAtual * (porcentagem / 100);
        setPreco(precoAtual - valorDesconto);
    }

    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("Autor: " + autor);
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    
}
