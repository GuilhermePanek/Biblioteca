package arvore;

import java.util.*;

public class BFS {

    public static boolean buscar(No raiz, String titulo) {

        Queue<No> fila = new LinkedList<>();
        fila.add(raiz);

        while (!fila.isEmpty()) {

            No node = fila.poll();

            System.out.println("BFS visitando: " + node.livro);

            if (node.livro.titulo.equalsIgnoreCase(titulo))
                return true;

            if (node.esquerda != null) fila.add(node.esquerda);
            if (node.direita != null) fila.add(node.direita);
        }

        return false;
    }
}
