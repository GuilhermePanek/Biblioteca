package grafo;

import model.Livro;
import java.util.*;

public class Grafo {

    private HashMap<Livro, Set<Livro>> grafo = new HashMap<>();

    public void adicionarLivro(Livro l) {
        grafo.putIfAbsent(l, new HashSet<>());
    }

    public void conectar(Livro a, Livro b) {
        grafo.get(a).add(b);
        grafo.get(b).add(a);
    }

    public HashMap<Livro, Set<Livro>> getGrafo() {
        return grafo;
    }
}
