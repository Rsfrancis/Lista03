import java.util.Scanner;

public class q12 {
    // p(0) = 0, p(1) = 1, p(n) = 2*p(n-1) + p(n-2)
    public static long pell(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return 2 * pell(n - 1) + pell(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite N: ");
        int n = sc.nextInt();
        System.out.println("O " + n + "-ésimo número de Pell é: " + pell(n));
        sc.close();
    }
}