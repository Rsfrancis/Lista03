import java.util.Scanner;

public class q5 {
    // Considera n >= 0
    public static String decimalParaBinario(int n) {
        if (n < 2) {
            return String.valueOf(n);
        }
        return decimalParaBinario(n / 2) + (n % 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int n = sc.nextInt();
        System.out.println("Binário: " + decimalParaBinario(n));
        sc.close();
    }
}