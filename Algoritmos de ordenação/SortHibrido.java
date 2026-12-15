//Adrian do Couto Martins
//Gabriel Torres Machado

public class SortHibrido{

    /*
        Justificativa: Como o Quicksort usa chamadas recursivas, com tamanhos de vetores pequenos ele se torna ineficiente, já o insertionSort tem um melhor desempenho em vetores menores e nesse caso um vetor praticamente ordenado pelo Quicksort.
        Testes mostraram que quanto menor for o limite maior a velocidade do algoritmo.
     */
    private static final int LIMITE = 10; //TESTES REALIZADOS COM 50, 100, 200 e 300 de limite mostram q o algoritmo aumenta em tempo médio de execução.

    public static void ordenador(int[] vetor, int esq, int dir){
        if ((dir - esq + 1) <= LIMITE) {
            insertionSort(vetor, esq, dir);
        } else if (esq < dir) {
            int p = particao(vetor, esq, dir);
            ordenador(vetor, esq, p);
            ordenador(vetor, p + 1, dir);
        }
    }

    private static void insertionSort(int[] vetor, int esq, int dir){
        for (int i = esq + 1; i <= dir; i++) {
            int chave = vetor[i];
            int j = i - 1;

            while (j >= esq && vetor[j] > chave) {
                vetor[j + 1] = vetor[j];
                j--;
            }
            vetor[j + 1] = chave;
        }
    }

    static int particao(int[] vetor, int esq, int dir){
        int meio = (int)((esq + dir) / 2);
        int pivo = vetor[meio];
        int i = esq - 1;
        int j = dir + 1;

        while(true){
            do{
                i++;
            }while(vetor[i] < pivo);
            do{
                j--;
            }while(vetor[j] > pivo);
            if(i >= j){
                return j;
            }

            int aux = vetor[i];
            vetor[i] = vetor[j];
            vetor[j] = aux;
        }
    }

public static void main(String[] args){
        int tamanhoVetor = 1000000;

        int[] vetor = new int[tamanhoVetor];
        java.util.Random random = new java.util.Random();

        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(1000000);
        }

        System.out.println("Ordenando um vetor de " + tamanhoVetor + " elementos...");

        long inicio = System.nanoTime();

        ordenador(vetor, 0, vetor.length - 1);

        long fim = System.nanoTime();

        System.out.printf("Tempo de execução: %.4f ms\n", (fim - inicio) / 1_000_000.0);
    }
}
