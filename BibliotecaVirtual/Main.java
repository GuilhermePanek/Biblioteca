import model.Livro;
import arvore.*;
import ordenacao.*;
import grafo.*;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        ArvoreBinaria arvore = new ArvoreBinaria();

        Livro l1 = new Livro("Dom Casmurro");
        Livro l2 = new Livro("O Hobbit");
        Livro l3 = new Livro("1984");

        arvore.inserir(l1);
        arvore.inserir(l2);
        arvore.inserir(l3);

        System.out.println("\n=== DFS ===");
        DFS.buscar(arvore.raiz, "1984");

        System.out.println("\n=== BFS ===");
        BFS.buscar(arvore.raiz, "1984");

        String[] nomes = {"Zorro", "Ana", "Carlos", "Beatriz"};

        BubbleSort.ordenar(nomes);
        System.out.println("\nBubble comparações: " + BubbleSort.comparacoes);

        MergeSort.ordenar(nomes);
        System.out.println("Merge comparações: " + MergeSort.comparacoes);

        Grafo grafo = new Grafo();

        grafo.adicionarLivro(l1);
        grafo.adicionarLivro(l2);
        grafo.adicionarLivro(l3);

        grafo.conectar(l1, l2);
        grafo.conectar(l2, l3);

        Map<Livro, Integer> dist =
                Dijkstra.executar(grafo.getGrafo(), l1);

        System.out.println("\n=== RECOMENDAÇÕES ===");
        for (Livro l : dist.keySet()) {
            System.out.println(l + " -> " + dist.get(l));
        }
    }
}
