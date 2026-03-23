import java.util.Scanner;
public class Task3Prime {
    public static boolean isPrime(int n, int d) {
        if (n < 2) {
            return false;
        }
        if (d == 1) {
            return true;
        }
        if (n % d == 0) {
            return false;
        }
        return isPrime(n, d - 1);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        if (isPrime(n, n - 1)) {
            System.out.println("Prime");
        } else {
            System.out.println("Composite");
        }
    }
}