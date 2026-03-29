import java.util.Scanner;

public class Task3 {

    public static int power(int b, int n) {
        if (n == 0) return 1;
        return b * power(b, n - 1);
    }

    public static int sumPowers(int b, int n) {
        if (n == 0) return 1; // b^0
        return power(b, n) + sumPowers(b, n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base (b): ");
        int b = sc.nextInt();

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int result = sumPowers(b, n);

        System.out.println("Sum of powers = " + result);
    }
}