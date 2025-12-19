import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите строку для проверки: ");
        String input = scanner.nextLine();
        String cleanedString = input.replaceAll("\\s+", "").toLowerCase();
        String reversedString = new StringBuilder(cleanedString).reverse().toString();
        if (cleanedString.equals(reversedString)) {
            System.out.println("Да, это палиндром!");
        } else {
            System.out.println("Нет, это не палиндром.");
        }
        scanner.close();
    }
}