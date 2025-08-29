import java.util.Scanner;

public class PasswordStrengthChecker {

    // ANSI color codes
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String YELLOW = "\u001B[33m";
    public static final String GREEN = "\u001B[32m";

    // Method to check password strength
    public static int calculateStrength(String password) {
        int score = 0;

        if (password.length() >= 8) score++;  // length check
        if (password.matches(".*[A-Z].*")) score++; // uppercase
        if (password.matches(".*[a-z].*")) score++; // lowercase
        if (password.matches(".*[0-9].*")) score++; // digit
        if (password.matches(".*[!@#$%^&*(),.?\":{}|<>].*")) score++; // special char

        return score;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a password to check: ");
        String password = sc.nextLine();

        int strength = calculateStrength(password);

        if (strength <= 2) {
            System.out.println(RED + "Password Strength: WEAK ❌" + RESET);
            System.out.println("Tip: Use at least 8 characters, mix upper/lowercase, digits, and symbols.");
        } else if (strength <= 4) {
            System.out.println(YELLOW + "Password Strength: MEDIUM ⚠️" + RESET);
            System.out.println("Tip: Add more variety (numbers/symbols) to make it stronger.");
        } else {
            System.out.println(GREEN + "Password Strength: STRONG ✅" + RESET);
            System.out.println("Good job! This password is quite secure.");
        }

        sc.close();
    }
}
