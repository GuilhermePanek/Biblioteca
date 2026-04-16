package grafo;

import model.Livro;
import java.util.*;

public class Dijkstra {

    public static Map<Livro, Integer> executar(
            HashMap<Livro, Set<Livro>> grafo, Livro origem) {

        Map<Livro, Integer> dist = new HashMap<>();
        Queue<Livro> fila = new LinkedList<>();

        dist.put(origem, 0);
        fila.add(origem);

        while (!fila.isEmpty()) {

            Livro atual = fila.poll();

            for (Livro vizinho : grafo.getOrDefault(atual, new HashSet<>())) {

                if (!dist.containsKey(vizinho)) {
                    dist.put(vizinho, dist.get(atual) + 1);
                    fila.add(vizinho);
                }
            }
        }

        return dist;
    }
}
