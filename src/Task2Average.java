import java.util.Scanner;
public class Task2Average {
    public static int sum(int n, Scanner scanner) {
        if (n == 0) {
            return 0;
        }
        return scanner.nextInt() + sum(n - 1, scanner);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int total = sum(n, scanner);
        double average = (double) total / n;

        System.out.println(average);
    }
}