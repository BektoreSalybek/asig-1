import java.util.Scanner;

public class Task4 {

    public static void reverse(int n, Scanner sc) {
        if (n == 0) return;

        int x = sc.nextInt(); // input
        reverse(n - 1, sc);   // recursion
        System.out.print(x + " "); // output (reverse)
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        System.out.println("Enter numbers:");
        reverse(n, sc);
    }
}