public class MainBubbleSort {
    public static void imprimirVetor(String rotulo, int[] vetor) {
        System.out.print(rotulo + ": ");
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i]);
            if (i < vetor.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void bubbleSort(int[] vetor) {
        int n = vetor.length;
        for (int i = 0; i < n - 1; i++) {
            boolean trocou = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                    trocou = true;
                }
            }
            if (!trocou) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] numeros = {42, 7, 19, 3, 25};

        imprimirVetor("Antes", numeros);
        bubbleSort(numeros);
        imprimirVetor("Depois", numeros);
    }
}
