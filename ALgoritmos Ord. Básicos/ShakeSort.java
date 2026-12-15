public class ShakeSort{

    public static void ordenador(int[] vetor){

        int aux, j;
        int fim = vetor.length - 1;
        int inicio = 0;

    while(inicio < fim){
        for(j = 0; j < fim; j++){
            if(vetor[j] > vetor[j + 1]){
                aux = vetor[j];
                vetor[j] = vetor[j + 1];
                vetor[j + 1] = aux;
                }
            }
            fim--;

        for(j = fim; j > inicio; j--){
            if(vetor[j] < vetor[j - 1]){
                aux = vetor[j];
                vetor[j] = vetor[j - 1];
                vetor[j - 1] = aux;
                }
            }

        inicio++;

        }

    }

}

