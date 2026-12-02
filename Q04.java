import java.util.Scanner;

public class q4 {
    public static long fatorial(int n) {
        if (n == 0) {
            return 1;
        }
        return n * fatorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite n: ");
        int n = sc.nextInt();
        System.out.println("Fatorial de " + n + " = " + fatorial(n));
        sc.close();
    }
}