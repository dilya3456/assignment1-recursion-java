import java.util.Scanner;
public class Task8OnlyDigits {
    public static boolean onlyDigits(String s, int i) {
        if (i == s.length()) {
            return true;
        }
        if (!Character.isDigit(s.charAt(i))) {
            return false;
        }
        return onlyDigits(s, i + 1);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        if (onlyDigits(s, 0)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}