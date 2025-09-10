import java.util.Scanner;

public class Task14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        sc.close();

        // Split on one or more non-letter characters
        String[] tokens = input.trim().split("[^A-Za-z]+");

        // If input is empty or contains only non-letter chars
        if (input.trim().isEmpty()) {
            System.out.println(0);
        } else {
            System.out.println(tokens.length);
            for (String token : tokens) {
                if (!token.isEmpty()) {
                    System.out.println(token);
                }
            }
        }
    }
}
