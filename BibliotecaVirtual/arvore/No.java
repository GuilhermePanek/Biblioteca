package arvore;

import model.Livro;

public class No {
    public Livro livro;
    public No esquerda, direita;

    public No(Livro livro) {
        this.livro = livro;
    }
}
