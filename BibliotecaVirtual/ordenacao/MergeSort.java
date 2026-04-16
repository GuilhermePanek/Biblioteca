package ordenacao;

public class MergeSort {

    public static long comparacoes;

    public static String[] ordenar(String[] arr) {

        arr = arr.clone();

        if (arr.length < 2) return arr;

        int meio = arr.length / 2;

        String[] esquerda = new String[meio];
        String[] direita = new String[arr.length - meio];

        System.arraycopy(arr, 0, esquerda, 0, meio);
        System.arraycopy(arr, meio, direita, 0, direita.length);

        esquerda = ordenar(esquerda);
        direita = ordenar(direita);

        merge(arr, esquerda, direita);

        return arr;
    }

    private static void merge(String[] arr, String[] esq, String[] dir) {

        int i = 0, j = 0, k = 0;

        while (i < esq.length && j < dir.length) {

            comparacoes++;

            if (esq[i].compareTo(dir[j]) <= 0)
                arr[k++] = esq[i++];
            else
                arr[k++] = dir[j++];
        }

        while (i < esq.length) arr[k++] = esq[i++];
        while (j < dir.length) arr[k++] = dir[j++];
    }
}
