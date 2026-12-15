import java.util.ArrayList;

public class BucketSort {

    public static void insertionSort(ArrayList<Integer> bucket) {
        int n = bucket.size();
        for (int i = 1; i < n; i++) {
            int chave = bucket.get(i);
            int j = i - 1;

            while (j >= 0 && bucket.get(j) > chave) {
                bucket.set(j + 1, bucket.get(j));
                j--;
            }
            bucket.set(j + 1, chave);
        }
    }

    public static void ordenar(int[] vetor) {
        int n = vetor.length;
        if (n <= 1) return;

        int max = vetor[0], min = vetor[0];
        for (int i = 1; i < n; i++) {
            if (vetor[i] > max) max = vetor[i];
            if (vetor[i] < min) min = vetor[i];
        }

        ArrayList<Integer>[] buckets = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            buckets[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            int bucketIndice;
            if (max == min) {
                bucketIndice = 0;
            } else {
                bucketIndice = (int) ((long) (vetor[i] - min) * (n - 1) / (max - min));
            }
            buckets[bucketIndice].add(vetor[i]);
        }

        for (int i = 0; i < n; i++) {
            insertionSort(buckets[i]);
        }

        int indice = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < buckets[i].size(); j++) {
                vetor[indice] = buckets[i].get(j);
                indice++;
            }
        }
    }
}
