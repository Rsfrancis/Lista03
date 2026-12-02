import java.util.Scanner;

public class q7 {
    public static boolean ehPrimo(int n, int divisor) {
        if (n < 2) {
            return false;
        }
        if (divisor * divisor > n) {
            return true; // nenhum divisor encontrado até a raiz de n
        }
        if (n % divisor == 0) {
            return false;
        }
        return ehPrimo(n, divisor + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = sc.nextInt();

        if (ehPrimo(n, 2)) {
            System.out.println(n + " é primo");
        } else {
            System.out.println(n + " não é primo");
        }
        sc.close();
    }
}