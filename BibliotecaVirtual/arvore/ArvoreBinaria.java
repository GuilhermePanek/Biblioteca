package arvore;

import model.Livro;

public class ArvoreBinaria {
    public No raiz;

    public void inserir(Livro livro) {
        raiz = inserirRec(raiz, livro);
    }

    private No inserirRec(No raiz, Livro livro) {
        if (raiz == null) return new No(livro);

        if (livro.titulo.compareToIgnoreCase(raiz.livro.titulo) < 0)
            raiz.esquerda = inserirRec(raiz.esquerda, livro);
        else
            raiz.direita = inserirRec(raiz.direita, livro);

        return raiz;
    }
}
