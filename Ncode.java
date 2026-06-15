import java.util.Scanner;

public class CommandValidator {

    // Naive String Matching Function
    public static boolean naiveMatch(String text, String pattern) {

        if (text.length() < pattern.length()) {
            return false;
        }

        for (int i = 0; i <= text.length() - pattern.length(); i++) {

            int j;

            for (j = 0; j < pattern.length(); j++) {
                if (text.charAt(i + j) != pattern.charAt(j)) {
                    break;
                }
            }

            if (j == pattern.length()) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] validCommands = {"START", "STOP", "PAUSE"};

        System.out.print("Enter Command: ");
        String command = sc.nextLine().toUpperCase();

        boolean found = false;

        for (String keyword : validCommands) {

            if (naiveMatch(command, keyword)) {
                System.out.println("Valid Command Found: " + keyword);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Invalid Command");
        }

        sc.close();
    }
}
