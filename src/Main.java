import java.util.Scanner;
import java.util.Arrays;

public class Main {

    // Função recursiva para inverter o vetor
    public static void inverter(int[] vetor, int inicio, int fim) {
        if (inicio >= fim) {
            return; // Caso base
        }

        // Troca os elementos das extremidades
        int temp = vetor[inicio];
        vetor[inicio] = vetor[fim];
        vetor[fim] = temp;

        // Chamada recursiva para os próximos índices
        inverter(vetor, inicio + 1, fim - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada do tamanho do vetor
        System.out.print("Digite o tamanho do vetor: ");
        int n = scanner.nextInt();

        int[] vetor = new int[n];

        // Entrada dos elementos do vetor
        System.out.println("Digite os elementos do vetor:");
        for (int i = 0; i < n; i++) {
            vetor[i] = scanner.nextInt();
        }

        // Exibe o vetor original
        System.out.println("Vetor original: " + Arrays.toString(vetor));

        // Inverte o vetor
        inverter(vetor, 0, vetor.length - 1);

        // Exibe o vetor invertido
        System.out.println("Vetor invertido: " + Arrays.toString(vetor));

        scanner.close();
    }
}
