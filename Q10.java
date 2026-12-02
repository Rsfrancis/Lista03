import java.util.Scanner;

public class q10 {
    // x^k usando apenas multiplicação (sem Math.pow), considerando k >= 0
    public static long potencia(int x, int k) {
        if (k == 0) {
            return 1;
        }
        return x * potencia(x, k - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite x: ");
        int x = sc.nextInt();
        System.out.print("Digite k: ");
        int k = sc.nextInt();
        System.out.println(x + "^" + k + " = " + potencia(x, k));
        sc.close();
    }
}