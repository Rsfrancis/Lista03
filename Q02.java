import java.util.Locale;
import java.util.Scanner;

public class q2 {
    public static void selectionSort(double[] v) {
        for (int i = 0; i < v.length - 1; i++) {
            int menor = i;
            for (int j = i + 1; j < v.length; j++) {
                if (v[j] < v[menor]) {
                    menor = j;
                }
            }
            double aux = v[i];
            v[i] = v[menor];
            v[menor] = aux;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); // aceita ponto como separador decimal

        int s = sc.nextInt();

        for (int k = 1; k <= s; k++) {
            int n = sc.nextInt();
            double[] precos = new double[n];
            for (int i = 0; i < n; i++) {
                precos[i] = sc.nextDouble();
            }

            selectionSort(precos);

            System.out.print("Precos ordenados da secao " + k + ":");
            for (int i = 0; i < n; i++) {
                System.out.printf(Locale.US, " %.2f", precos[i]);
            }
            System.out.println();
            System.out.printf(Locale.US, "Preco mais barato da secao %d: %.2f%n", k, precos[0]);
            System.out.printf(Locale.US, "Preco mais caro da secao %d: %.2f%n", k, precos[n - 1]);
        }
        sc.close();
    }
}