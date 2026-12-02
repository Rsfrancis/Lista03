import java.util.Scanner;

public class q1 {
    public static void insertionSort(int[] v) {
        for (int i = 1; i < v.length; i++) {
            int chave = v[i];
            int j = i - 1;
            while (j >= 0 && v[j] > chave) {
                v[j + 1] = v[j];
                j--;
            }
            v[j + 1] = chave;
        }
    }

    public static double mediana(int[] v) {
        int n = v.length;
        if (n % 2 == 1) {
            return v[n / 2];
        }
        return (v[n / 2 - 1] + v[n / 2]) / 2.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();

        for (int k = 1; k <= p; k++) {
            int n = sc.nextInt();
            int[] vendas = new int[n];
            for (int i = 0; i < n; i++) {
                vendas[i] = sc.nextInt();
            }

            insertionSort(vendas);

            System.out.print("Vendas ordenadas do produto " + k + ":");
            for (int i = 0; i < n; i++) {
                System.out.print(" " + vendas[i]);
            }
            System.out.println();
            System.out.println("Mediana das vendas do produto " + k + ": " + mediana(vendas));
        }
        sc.close();
    }
}