import java.math.BigInteger;
import java.util.Scanner;

public class Task20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();  // Read input as a string
        BigInteger number = new BigInteger(input);  // Convert to BigInteger

        // isProbablePrime(int certainty) returns true if number is probably prime
        // Using certainty = 10 is usually enough for most cases
        if (number.isProbablePrime(10)) {
            System.out.println("prime");
        } else {
            System.out.println("not prime");
        }
        
        sc.close();
    }
}
