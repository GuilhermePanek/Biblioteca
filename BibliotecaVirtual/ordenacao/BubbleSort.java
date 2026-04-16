package ordenacao;

public class BubbleSort {

    public static long comparacoes;

    public static String[] ordenar(String[] arr) {

        comparacoes = 0;
        arr = arr.clone();

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {

                comparacoes++;

                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    String temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        return arr;
    }
}
