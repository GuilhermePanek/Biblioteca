package arvore;

public class DFS {
    public static boolean buscar(No node, String titulo) {

        if (node == null) return false;

        System.out.println("DFS visitando: " + node.livro);

        if (node.livro.titulo.equalsIgnoreCase(titulo))
            return true;

        return buscar(node.esquerda, titulo) ||
               buscar(node.direita, titulo);
    }
}
