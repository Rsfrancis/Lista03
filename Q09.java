import java.util.Scanner;

public class q9 {
    // 1 + 1/2 + 1/3 + ... + 1/N
    public static double somaInversos(int n) {
        if (n == 1) {
            return 1.0;
        }
        return 1.0 / n + somaInversos(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite N (positivo): ");
        int n = sc.nextInt();
        System.out.println("Resultado: " + somaInversos(n));
        sc.close();
    }
}