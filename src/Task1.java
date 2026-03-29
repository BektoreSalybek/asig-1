import java.util.Scanner;

public class Task1 {

    public static int sumSquares(int n) {
        if (n == 1) return 1;
        return n * n + sumSquares(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("n: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("n must be positive");
            return;
        }

        int result = sumSquares(n);
        System.out.println(result);
    }
}