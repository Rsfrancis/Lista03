import java.util.Scanner;

public class q3 {
    // Ordem decrescente
    public static void bubbleSort(int[] v) {
        for (int i = 0; i < v.length - 1; i++) {
            for (int j = 0; j < v.length - 1 - i; j++) {
                if (v[j] < v[j + 1]) {
                    int aux = v[j];
                    v[j] = v[j + 1];
                    v[j + 1] = aux;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] av = new int[n];

        for (int i = 0; i < n; i++) {
            av[i] = sc.nextInt();
        }

        bubbleSort(av);

        System.out.print("Avaliacoes ordenadas:");
        for (int i = 0; i < n; i++) {
            System.out.print(" " + av[i]);
        }
        System.out.println();
        System.out.println("Melhor avaliacao: " + av[0]);
        System.out.println("Pior avaliacao: " + av[n - 1]);
        sc.close();
    }
}