import java.util.Scanner;

public class q11 {
    // f(0) = 0, f(1) = 0, f(2) = 1, f(n) = f(n-1) + f(n-2) + f(n-3)
    public static int tribonacci(int n) {
        if (n == 0 || n == 1) {
            return 0;
        }
        if (n == 2) {
            return 1;
        }
        return tribonacci(n - 1) + tribonacci(n - 2) + tribonacci(n - 3);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite N (positivo): ");
        int n = sc.nextInt();
        int resultado = tribonacci(n);
        System.out.println("O " + n + "-ésimo número de Tribonacci é: " + resultado);
        sc.close();
    }
}